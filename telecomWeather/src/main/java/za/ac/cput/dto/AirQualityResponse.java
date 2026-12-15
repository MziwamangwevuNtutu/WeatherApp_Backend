package za.ac.cput.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AirQualityResponse {

    private Current current;

    public Current getCurrent() { return current; }
    public void setCurrent(Current current) { this.current = current; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Current {
        @JsonProperty("european_aqi")
        private Integer europeanAqi;

        @JsonProperty("pm2_5")
        private Double pm25;

        public Integer getEuropeanAqi() { return europeanAqi; }
        public void setEuropeanAqi(Integer europeanAqi) { this.europeanAqi = europeanAqi; }
        public Double getPm25() { return pm25; }
        public void setPm25(Double pm25) { this.pm25 = pm25; }
    }
}