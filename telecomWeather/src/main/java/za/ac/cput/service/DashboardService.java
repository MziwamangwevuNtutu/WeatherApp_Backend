package za.ac.cput.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import za.ac.cput.domain.DashboardData;
import za.ac.cput.dto.*;
import za.ac.cput.repository.DashboardDataRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class DashboardService {

    private static final Logger log = LoggerFactory.getLogger(DashboardService.class);

    private final DashboardDataRepository repository;
    private final RestTemplate restTemplate;
    private final GeocodingService geocodingService; // Inject our new fast service

    private static final String WEATHER_URL =
            "https://api.open-meteo.com/v1/forecast?latitude={lat}&longitude={lon}&current=temperature_2m,relative_humidity_2m,weather_code";
    private static final String HOURLY_URL =
            "https://api.open-meteo.com/v1/forecast?latitude={lat}&longitude={lon}&hourly=temperature_2m,precipitation_probability,weather_code&forecast_hours=24&timezone=auto";
    private static final String DAILY_URL =
            "https://api.open-meteo.com/v1/forecast?latitude={lat}&longitude={lon}&daily=temperature_2m_max,temperature_2m_min,precipitation_probability_max,weather_code&forecast_days={days}&timezone=auto";
    private static final String ARCHIVE_URL =
            "https://archive-api.open-meteo.com/v1/archive?latitude={lat}&longitude={lon}&start_date={start}&end_date={end}&daily=temperature_2m_max,temperature_2m_min,weather_code&timezone=auto";
    private static final String UV_URL =
            "https://api.open-meteo.com/v1/forecast?latitude={lat}&longitude={lon}&daily=uv_index_max&forecast_days=1&timezone=auto";
    private static final String AIR_QUALITY_URL =
            "https://air-quality-api.open-meteo.com/v1/air-quality?latitude={lat}&longitude={lon}&current=european_aqi,pm2_5";

    public DashboardService(DashboardDataRepository repository, RestTemplate restTemplate, GeocodingService geocodingService) {
        this.repository = repository;
        this.restTemplate = restTemplate;
        this.geocodingService = geocodingService;
    }

    public DashboardData getDashboardData(String city) {
        // Use the cached service!
        double[] coords = geocodingService.getCoordinates(city);

        WeatherResponse w = restTemplate.getForObject(WEATHER_URL, WeatherResponse.class, coords[0], coords[1]);
        if (w == null || w.getCurrent() == null) throw new RuntimeException("Failed to fetch weather data");

        DashboardData data = DashboardData.builder()
                .city(city)
                .temperature(w.getCurrent().getTemperature())
                .humidity(w.getCurrent().getHumidity())
                .weatherCondition(mapWeatherCode(w.getCurrent().getWeatherCode()))
                .build();
        return repository.save(data);
    }

    public List<DashboardData> getHistory(String city) {
        return repository.findTop10ByCityIgnoreCaseOrderBySavedAtDesc(city);
    }

    public List<ForecastPoint> getHourlyForecast(String city) {
        double[] c = geocodingService.getCoordinates(city);
        RawForecastResponse r = restTemplate.getForObject(HOURLY_URL, RawForecastResponse.class, c[0], c[1]);
        return mapHourly(r);
    }

    public List<ForecastPoint> get7DayForecast(String city) {
        double[] c = geocodingService.getCoordinates(city);
        RawForecastResponse r = restTemplate.getForObject(DAILY_URL, RawForecastResponse.class, c[0], c[1], 7);
        return mapDaily(r);
    }

    public List<ForecastPoint> getMonthlySummary(String city) {
        double[] c = geocodingService.getCoordinates(city);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String start = LocalDate.now().minusDays(30).format(fmt);
        String end = LocalDate.now().minusDays(1).format(fmt);
        RawForecastResponse r = restTemplate.getForObject(ARCHIVE_URL, RawForecastResponse.class, c[0], c[1], start, end);
        return mapDaily(r);
    }

    public HealthInfo getHealthInfo(String city) {
        double[] c = geocodingService.getCoordinates(city);
        RawForecastResponse uv = restTemplate.getForObject(UV_URL, RawForecastResponse.class, c[0], c[1]);
        AirQualityResponse aq = restTemplate.getForObject(AIR_QUALITY_URL, AirQualityResponse.class, c[0], c[1]);

        Double uvMax = (uv != null && uv.getDaily() != null && uv.getDaily().getUvIndexMax() != null && !uv.getDaily().getUvIndexMax().isEmpty()) ? uv.getDaily().getUvIndexMax().get(0) : null;
        Integer aqi = (aq != null && aq.getCurrent() != null) ? aq.getCurrent().getEuropeanAqi() : null;
        Double pm25 = (aq != null && aq.getCurrent() != null) ? aq.getCurrent().getPm25() : null;

        return new HealthInfo(uvMax, aqi, pm25, buildRecommendation(uvMax, aqi));
    }

    // --- Helper Methods ---
    private List<ForecastPoint> mapHourly(RawForecastResponse r) {
        List<ForecastPoint> list = new ArrayList<>();
        if (r == null || r.getHourly() == null || r.getHourly().getTime() == null) return list;
        RawForecastResponse.HourlyData h = r.getHourly();
        for (int i = 0; i < h.getTime().size(); i++) {
            Integer code = safeInt(h.getWeatherCode(), i);
            list.add(new ForecastPoint(h.getTime().get(i), safe(h.getTemperature2m(), i), null, null, safeInt(h.getPrecipitationProbability(), i), mapWeatherCode(code == null ? -1 : code)));
        }
        return list;
    }

    private List<ForecastPoint> mapDaily(RawForecastResponse r) {
        List<ForecastPoint> list = new ArrayList<>();
        if (r == null || r.getDaily() == null || r.getDaily().getTime() == null) return list;
        RawForecastResponse.DailyData d = r.getDaily();
        for (int i = 0; i < d.getTime().size(); i++) {
            Integer code = safeInt(d.getWeatherCode(), i);
            list.add(new ForecastPoint(d.getTime().get(i), null, safe(d.getTemperature2mMax(), i), safe(d.getTemperature2mMin(), i), safeInt(d.getPrecipitationProbabilityMax(), i), mapWeatherCode(code == null ? -1 : code)));
        }
        return list;
    }

    private String buildRecommendation(Double uv, Integer aqi) {
        boolean badAir = aqi != null && aqi > 80;
        boolean highUv = uv != null && uv > 6;
        if (badAir && highUv) return "Poor air quality and high UV — stay indoors.";
        if (badAir) return "Air quality is poor — limit outdoor exercise.";
        if (highUv) return "High UV index — wear sunscreen and a hat.";
        return "Conditions are good for outdoor activities. Enjoy your day!";
    }

    private Double safe(List<Double> l, int i) { return (l != null && i < l.size()) ? l.get(i) : null; }
    private Integer safeInt(List<Integer> l, int i) { return (l != null && i < l.size()) ? l.get(i) : null; }

    private String mapWeatherCode(int code) {
        if (code == 0) return "Sunny";
        if (code >= 1 && code <= 3) return "Cloudy";
        if (code >= 45 && code <= 48) return "Foggy";
        if (code >= 51 && code <= 67) return "Rainy";
        if (code >= 71 && code <= 77) return "Snowy";
        if (code >= 80 && code <= 82) return "Rainy";
        if (code >= 95) return "Stormy";
        return "Unknown";
    }
}