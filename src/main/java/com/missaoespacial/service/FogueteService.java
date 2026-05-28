package com.missaoespacial.service;

import com.missaoespacial.dto.FogueteRequest;
import com.missaoespacial.model.Foguete;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class FogueteService {

    private final List<Foguete> foguetes = new ArrayList<>();

    public Foguete cadastrar(FogueteRequest req) {
        Foguete f = new Foguete(req.getNome(), req.getCombustivelRestante(), req.getCargaMaxima());
        foguetes.add(f);
        return f;
    }

    public List<Foguete> listarTodos() {
        return foguetes;
    }

    public Optional<Foguete> buscarPorNome(String nome) {
        return foguetes.stream().filter(f -> f.getNome().equals(nome)).findFirst();
    }

    public boolean abastecer(String nome, float quantidade) {
        return buscarPorNome(nome).map(f -> {
            f.abastecer(quantidade);
            return true;
        }).orElse(false);
    }
}
