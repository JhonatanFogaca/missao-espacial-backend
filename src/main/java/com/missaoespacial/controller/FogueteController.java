package com.missaoespacial.controller;

import com.missaoespacial.dto.FogueteRequest;
import com.missaoespacial.model.Foguete;
import com.missaoespacial.service.FogueteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/foguetes")
public class FogueteController {

    private final FogueteService fogueteService;

    public FogueteController(FogueteService fogueteService) {
        this.fogueteService = fogueteService;
    }

    /** GET /api/foguetes — lista todos os foguetes cadastrados */
    @GetMapping
    public List<Foguete> listarTodos() {
        return fogueteService.listarTodos();
    }

    /** POST /api/foguetes — cadastra um novo foguete */
    @PostMapping
    public ResponseEntity<Foguete> cadastrar(@RequestBody FogueteRequest req) {
        return ResponseEntity.ok(fogueteService.cadastrar(req));
    }

    /** POST /api/foguetes/{nome}/abastecer — abastece um foguete */
    @PostMapping("/{nome}/abastecer")
    public ResponseEntity<Map<String, Object>> abastecer(
            @PathVariable String nome,
            @RequestParam float quantidade) {

        boolean ok = fogueteService.abastecer(nome, quantidade);
        if (!ok) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(Map.of(
                "mensagem", nome + " abastecido com " + quantidade + "t",
                "sucesso", true
        ));
    }
}
