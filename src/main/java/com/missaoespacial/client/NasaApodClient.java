package com.missaoespacial.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class NasaApodClient {

    private final RestTemplate restTemplate;

    @Value("${nasa.api.key}")
    private String apiKey;

    private static final String APOD_URL = "https://api.nasa.gov/planetary/apod?api_key=";

    public NasaApodClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> obterImagemDoDia() {
        String url = APOD_URL + apiKey;
        return restTemplate.getForObject(url, Map.class);
    }
}
