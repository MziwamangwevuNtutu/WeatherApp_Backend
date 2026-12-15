package za.ac.cput.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RawForecastResponse {

    private HourlyData hourly;
    private DailyData daily;

    public HourlyData getHourly() { return hourly; }
    public void setHourly(HourlyData hourly) { this.hourly = hourly; }
    public DailyData getDaily() { return daily; }
    public void setDaily(DailyData daily) { this.daily = daily; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class HourlyData {
        private List<String> time;
        @JsonProperty("temperature_2m")
        private List<Double> temperature2m;
        @JsonProperty("precipitation_probability")
        private List<Integer> precipitationProbability;
        @JsonProperty("weather_code")
        private List<Integer> weatherCode;

        public List<String> getTime() { return time; }
        public void setTime(List<String> time) { this.time = time; }
        public List<Double> getTemperature2m() { return temperature2m; }
        public void setTemperature2m(List<Double> t) { this.temperature2m = t; }
        public List<Integer> getPrecipitationProbability() { return precipitationProbability; }
        public void setPrecipitationProbability(List<Integer> p) { this.precipitationProbability = p; }
        public List<Integer> getWeatherCode() { return weatherCode; }
        public void setWeatherCode(List<Integer> w) { this.weatherCode = w; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class DailyData {
        private List<String> time;
        @JsonProperty("temperature_2m_max")
        private List<Double> temperature2mMax;
        @JsonProperty("temperature_2m_min")
        private List<Double> temperature2mMin;
        @JsonProperty("precipitation_probability_max")
        private List<Integer> precipitationProbabilityMax;
        @JsonProperty("weather_code")
        private List<Integer> weatherCode;
        @JsonProperty("uv_index_max")
        private List<Double> uvIndexMax;

        public List<String> getTime() { return time; }
        public void setTime(List<String> time) { this.time = time; }
        public List<Double> getTemperature2mMax() { return temperature2mMax; }
        public void setTemperature2mMax(List<Double> t) { this.temperature2mMax = t; }
        public List<Double> getTemperature2mMin() { return temperature2mMin; }
        public void setTemperature2mMin(List<Double> t) { this.temperature2mMin = t; }
        public List<Integer> getPrecipitationProbabilityMax() { return precipitationProbabilityMax; }
        public void setPrecipitationProbabilityMax(List<Integer> p) { this.precipitationProbabilityMax = p; }
        public List<Integer> getWeatherCode() { return weatherCode; }
        public void setWeatherCode(List<Integer> w) { this.weatherCode = w; }
        public List<Double> getUvIndexMax() { return uvIndexMax; }
        public void setUvIndexMax(List<Double> u) { this.uvIndexMax = u; }
    }
}