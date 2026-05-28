package com.missaoespacial.service;

import com.missaoespacial.model.Foguete;
import com.missaoespacial.model.Satelite;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class MissaoService {

    private final FogueteService fogueteService;
    private final SateliteService sateliteService;

    public MissaoService(FogueteService fogueteService, SateliteService sateliteService) {
        this.fogueteService = fogueteService;
        this.sateliteService = sateliteService;
    }

    public Map<String, Object> iniciarMissao(String nomeFoguete, String nomeSatelite) {
        Map<String, Object> resultado = new HashMap<>();

        Optional<Foguete> fogueteOpt = fogueteService.buscarPorNome(nomeFoguete);
        Optional<Satelite> sateliteOpt = sateliteService.buscarPorNome(nomeSatelite);

        if (fogueteOpt.isEmpty()) {
            resultado.put("sucesso", false);
            resultado.put("mensagem", "Foguete não encontrado: " + nomeFoguete);
            return resultado;
        }
        if (sateliteOpt.isEmpty()) {
            resultado.put("sucesso", false);
            resultado.put("mensagem", "Satélite não encontrado: " + nomeSatelite);
            return resultado;
        }

        Foguete foguete = fogueteOpt.get();
        Satelite satelite = sateliteOpt.get();

        if (foguete.getStatus().equals("Em órbita") || foguete.getStatus().equals("Falha")) {
            resultado.put("sucesso", false);
            resultado.put("mensagem", nomeFoguete + " já foi lançado ou falhou.");
            return resultado;
        }

        foguete.setSateliteCarregado(satelite);
        boolean lancou = foguete.lancar();

        resultado.put("sucesso", lancou);
        resultado.put("foguete", nomeFoguete);
        resultado.put("satelite", nomeSatelite);
        resultado.put("statusFoguete", foguete.getStatus());
        resultado.put("mensagem", lancou
                ? "Missão iniciada com sucesso!"
                : "Falha no lançamento: combustível insuficiente.");
        return resultado;
    }

    public Map<String, Object> statusGeral() {
        Map<String, Object> status = new HashMap<>();
        status.put("foguetes", fogueteService.listarTodos());
        status.put("satelites", sateliteService.listarTodos());
        return status;
    }
}
