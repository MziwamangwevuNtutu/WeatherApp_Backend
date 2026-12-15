package za.ac.cput.dto;

public class HealthInfo {
    private Double uvIndex;
    private Integer aqi;
    private Double pm25;
    private String recommendation;

    public HealthInfo() {}

    public HealthInfo(Double uvIndex, Integer aqi, Double pm25, String recommendation) {
        this.uvIndex = uvIndex;
        this.aqi = aqi;
        this.pm25 = pm25;
        this.recommendation = recommendation;
    }

    public Double getUvIndex() { return uvIndex; }
    public void setUvIndex(Double uvIndex) { this.uvIndex = uvIndex; }
    public Integer getAqi() { return aqi; }
    public void setAqi(Integer aqi) { this.aqi = aqi; }
    public Double getPm25() { return pm25; }
    public void setPm25(Double pm25) { this.pm25 = pm25; }
    public String getRecommendation() { return recommendation; }
    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }
}