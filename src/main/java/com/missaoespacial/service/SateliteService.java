package com.missaoespacial.service;

import com.missaoespacial.dto.SateliteRequest;
import com.missaoespacial.model.Satelite;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SateliteService {

    private final List<Satelite> satelites = new ArrayList<>();

    public Satelite cadastrar(SateliteRequest req) {
        Satelite s = new Satelite(req.getNome(), req.getMassa(), req.getOrbitaAlvo());
        satelites.add(s);
        return s;
    }

    public List<Satelite> listarTodos() {
        return satelites;
    }

    public Optional<Satelite> buscarPorNome(String nome) {
        return satelites.stream().filter(s -> s.getNome().equals(nome)).findFirst();
    }

    public boolean ativarPaineis(String nome) {
        return buscarPorNome(nome).map(s -> {
            s.ativarPaineis();
            return true;
        }).orElse(false);
    }

    public boolean abrirSatelite(String nome) {
        return buscarPorNome(nome)
                .map(Satelite::abrirSatelite)
                .orElse(false);
    }

    public boolean enviarDados(String nome, String mensagem) {
        return buscarPorNome(nome)
                .map(s -> s.enviarDados(mensagem))
                .orElse(false);
    }
}
