package com.missaoespacial.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class NasaSscClient {

    private final RestTemplate restTemplate;

    @Value("${nasa.api.key}")
    private String apiKey;

    // SSC Web Services base URL
    private static final String SSC_BASE_URL = "https://sscweb.gsfc.nasa.gov/WS/sscr/2";

    public NasaSscClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /** Lista os satélites disponíveis na base SSC da NASA */
    @SuppressWarnings("unchecked")
    public Map<String, Object> listarSatelitesNasa() {
        String url = SSC_BASE_URL + "/observatories";
        return restTemplate.getForObject(url, Map.class);
    }

    /** Busca a localização de um satélite pelo ID no SSC */
    @SuppressWarnings("unchecked")
    public Map<String, Object> buscarLocalizacao(String sateliteId) {
        String url = SSC_BASE_URL + "/locations/" + sateliteId;
        return restTemplate.getForObject(url, Map.class);
    }
}
