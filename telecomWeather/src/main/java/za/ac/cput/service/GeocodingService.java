package za.ac.cput.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import za.ac.cput.dto.GeocodingResponse;

@Service
public class GeocodingService {

    private final RestTemplate restTemplate;
    private static final String GEOCODING_URL =
            "https://geocoding-api.open-meteo.com/v1/search?name={city}&count=1&language=en&format=json";

    public GeocodingService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // THIS IS THE MAGIC: The first time this runs, it calls the API.
    // The second time, it returns the saved result instantly from memory!
    @Cacheable("cityCoordinates")
    public double[] getCoordinates(String city) {
        GeocodingResponse geo = restTemplate.getForObject(GEOCODING_URL, GeocodingResponse.class, city);

        if (geo == null || geo.getResults() == null || geo.getResults().isEmpty()) {
            throw new RuntimeException("City not found: " + city);
        }

        GeocodingResponse.Result loc = geo.getResults().get(0);
        return new double[]{loc.getLatitude(), loc.getLongitude()};
    }
}