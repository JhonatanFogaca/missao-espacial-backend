package com.missaoespacial.controller;

import com.missaoespacial.dto.MissaoRequest;
import com.missaoespacial.service.MissaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/missao")
public class MissaoController {

    private final MissaoService missaoService;

    public MissaoController(MissaoService missaoService) {
        this.missaoService = missaoService;
    }

    /** POST /api/missao/lancar — lança um foguete com um satélite */
    @PostMapping("/lancar")
    public ResponseEntity<Map<String, Object>> lancar(@RequestBody MissaoRequest req) {
        Map<String, Object> resultado = missaoService.iniciarMissao(req.getNomeFoguete(), req.getNomeSatelite());
        boolean sucesso = (boolean) resultado.get("sucesso");
        return sucesso ? ResponseEntity.ok(resultado) : ResponseEntity.badRequest().body(resultado);
    }

    /** GET /api/missao/status — retorna status de todos os foguetes e satélites */
    @GetMapping("/status")
    public Map<String, Object> status() {
        return missaoService.statusGeral();
    }
}
