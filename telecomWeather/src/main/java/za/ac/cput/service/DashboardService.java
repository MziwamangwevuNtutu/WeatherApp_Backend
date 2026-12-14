package za.ac.cput.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import za.ac.cput.domain.DashboardData;
import za.ac.cput.dto.GeocodingResponse;
import za.ac.cput.dto.WeatherResponse;
import za.ac.cput.repository.DashboardDataRepository;

import java.util.List;

@Service
public class DashboardService {

    private final DashboardDataRepository repository;
    private final RestTemplate restTemplate;

    // Open-Meteo API URLs
    private static final String GEOCODING_URL = "https://geocoding-api.open-meteo.com/v1/search?name={city}&count=1&language=en&format=json";
    private static final String WEATHER_URL = "https://api.open-meteo.com/v1/forecast?latitude={lat}&longitude={lon}&current=temperature_2m,relative_humidity_2m,weather_code";

    public DashboardService(DashboardDataRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public DashboardData getDashboardData(String city) {
        // 1. Get Coordinates
        GeocodingResponse geoResponse = restTemplate.getForObject(GEOCODING_URL, GeocodingResponse.class, city);

        if (geoResponse == null || geoResponse.getResults() == null || geoResponse.getResults().isEmpty()) {
            throw new RuntimeException("City not found: " + city);
        }

        GeocodingResponse.Result location = geoResponse.getResults().get(0);
        double lat = location.getLatitude();
        double lon = location.getLongitude();

        // 2. Get Real Weather
        WeatherResponse weatherResponse = restTemplate.getForObject(WEATHER_URL, WeatherResponse.class, lat, lon);

        double realTemp = weatherResponse.getCurrent().getTemperature();
        int realHumidity = weatherResponse.getCurrent().getHumidity();
        String realCondition = mapWeatherCode(weatherResponse.getCurrent().getWeatherCode());

        // 3. Build and Save
        DashboardData data = DashboardData.builder()
                .city(city)
                .temperature(realTemp)
                .humidity(realHumidity)
                .weatherCondition(realCondition)
                .build();

        return repository.save(data);
    }

    public List<DashboardData> getHistory(String city) {
        return repository.findTop10ByCityIgnoreCaseOrderBySavedAtDesc(city);
    }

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