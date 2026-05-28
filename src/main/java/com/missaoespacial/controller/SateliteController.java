package com.missaoespacial.controller;

import com.missaoespacial.dto.MensagemRequest;
import com.missaoespacial.dto.SateliteRequest;
import com.missaoespacial.model.Satelite;
import com.missaoespacial.service.SateliteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/satelites")
public class SateliteController {

    private final SateliteService sateliteService;

    public SateliteController(SateliteService sateliteService) {
        this.sateliteService = sateliteService;
    }

    /** GET /api/satelites — lista todos os satélites */
    @GetMapping
    public List<Satelite> listarTodos() {
        return sateliteService.listarTodos();
    }

    /** POST /api/satelites — cadastra um novo satélite */
    @PostMapping
    public ResponseEntity<Satelite> cadastrar(@RequestBody SateliteRequest req) {
        return ResponseEntity.ok(sateliteService.cadastrar(req));
    }

    /** POST /api/satelites/{nome}/paineis — ativa os painéis solares */
    @PostMapping("/{nome}/paineis")
    public ResponseEntity<Map<String, Object>> ativarPaineis(@PathVariable String nome) {
        boolean ok = sateliteService.ativarPaineis(nome);
        if (!ok) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(Map.of("mensagem", "Painéis de " + nome + " ativados.", "sucesso", true));
    }

    /** POST /api/satelites/{nome}/abrir — abre o satélite */
    @PostMapping("/{nome}/abrir")
    public ResponseEntity<Map<String, Object>> abrirSatelite(@PathVariable String nome) {
        boolean ok = sateliteService.abrirSatelite(nome);
        if (!ok) return ResponseEntity.badRequest().body(
                Map.of("mensagem", "Não foi possível abrir o satélite (energia insuficiente).", "sucesso", false));
        return ResponseEntity.ok(Map.of("mensagem", nome + " aberto com sucesso.", "sucesso", true));
    }

    /** POST /api/satelites/{nome}/mensagem — envia dados do satélite */
    @PostMapping("/{nome}/mensagem")
    public ResponseEntity<Map<String, Object>> enviarDados(
            @PathVariable String nome,
            @RequestBody MensagemRequest req) {

        boolean ok = sateliteService.enviarDados(nome, req.getConteudo());
        if (!ok) return ResponseEntity.badRequest().body(
                Map.of("mensagem", "Satélite não pode enviar dados agora.", "sucesso", false));
        return ResponseEntity.ok(Map.of("mensagem", "Dados enviados por " + nome, "sucesso", true));
    }
}
