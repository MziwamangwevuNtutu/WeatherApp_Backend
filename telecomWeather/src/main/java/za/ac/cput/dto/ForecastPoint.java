package za.ac.cput.dto;

public class ForecastPoint {
    private String date;
    private Double temperature;
    private Double temperatureMax;
    private Double temperatureMin;
    private Integer precipitationProbability;
    private String condition;

    public ForecastPoint() {}

    public ForecastPoint(String date, Double temperature, Double temperatureMax,
                         Double temperatureMin, Integer precipitationProbability, String condition) {
        this.date = date;
        this.temperature = temperature;
        this.temperatureMax = temperatureMax;
        this.temperatureMin = temperatureMin;
        this.precipitationProbability = precipitationProbability;
        this.condition = condition;
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public Double getTemperatureMax() { return temperatureMax; }
    public void setTemperatureMax(Double temperatureMax) { this.temperatureMax = temperatureMax; }
    public Double getTemperatureMin() { return temperatureMin; }
    public void setTemperatureMin(Double temperatureMin) { this.temperatureMin = temperatureMin; }
    public Integer getPrecipitationProbability() { return precipitationProbability; }
    public void setPrecipitationProbability(Integer p) { this.precipitationProbability = p; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
}