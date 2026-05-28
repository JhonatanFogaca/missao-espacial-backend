package com.missaoespacial.controller;

import com.missaoespacial.client.NasaApodClient;
import com.missaoespacial.client.NasaSscClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/nasa")
public class NasaController {

    private final NasaApodClient apodClient;
    private final NasaSscClient sscClient;

    public NasaController(NasaApodClient apodClient, NasaSscClient sscClient) {
        this.apodClient = apodClient;
        this.sscClient = sscClient;
    }

    /** GET /api/nasa/apod — Astronomy Picture of the Day */
    @GetMapping("/apod")
    public ResponseEntity<Map<String, Object>> apod() {
        try {
            return ResponseEntity.ok(apodClient.obterImagemDoDia());
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("erro", "Falha ao buscar APOD: " + e.getMessage()));
        }
    }

    /** GET /api/nasa/ssc/satelites — lista satélites do SSC da NASA */
    @GetMapping("/ssc/satelites")
    public ResponseEntity<Map<String, Object>> satelitesNasa() {
        try {
            return ResponseEntity.ok(sscClient.listarSatelitesNasa());
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("erro", "Falha ao buscar SSC: " + e.getMessage()));
        }
    }

    /** GET /api/nasa/ssc/satelites/{id}/localizacao — localização de um satélite no SSC */
    @GetMapping("/ssc/satelites/{id}/localizacao")
    public ResponseEntity<Map<String, Object>> localizacaoSatelite(@PathVariable String id) {
        try {
            return ResponseEntity.ok(sscClient.buscarLocalizacao(id));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("erro", "Falha ao buscar localização: " + e.getMessage()));
        }
    }
}
