package com.missaoespacial.model;

import java.util.ArrayList;
import java.util.List;

public class CC {
    private List<Foguete> foguetes;
    private List<Satelite> satelites;

    public CC() {
        this.foguetes = new ArrayList<>();
        this.satelites = new ArrayList<>();
    }

    public void adicionarFoguete(Foguete foguete) {
        foguetes.add(foguete);
    }

    public void adicionarSatelite(Satelite satelite) {
        satelites.add(satelite);
    }

    public void iniciarMissao(String nomeFoguete, String nomeSatelite) {
        Foguete foguete = buscarFoguetePorNome(nomeFoguete);
        Satelite satelite = buscarSatelitePorNome(nomeSatelite);

        if (foguete == null || satelite == null) {
            System.out.println("Foguete ou satélite não encontrado");
            return;
        }

        if (foguete.getStatus().equals("Em órbita") || foguete.getStatus().equals("Falha")) {
            System.out.printf("%s já foi lançado ou falhou!%n", nomeFoguete);
            return;
        }

        foguete.setSateliteCarregado(satelite);
        System.out.printf("%nMissão iniciada: %s carregando %s%n", nomeFoguete, nomeSatelite);
        foguete.lancar();
    }

    public void statusMissao() {
        System.out.println("\nStatus da Missão:");
        for (Foguete f : foguetes) {
            System.out.printf("%s - %s%n", f.getNome(), f.getStatus());
        }
        for (Satelite s : satelites) {
            System.out.printf("%s - %s%n", s.getNome(), s.getStatus());
        }
    }

    public void missaoAbertura() {
        System.out.println("Ativando Painéis Solares...");
        for (Satelite s : satelites) {
            s.ativarPaineis();
        }
        System.out.println("\nAbrindo Satélites...");
        for (Satelite s : satelites) {
            s.abrirSatelite();
        }
    }

    public void relatorios() {
        System.out.println("Relatório dos Foguetes:");
        for (Foguete f : foguetes) {
            System.out.printf("Foguete: %s | Status: %s | Combustível: %.1f%n",
                    f.getNome(), f.getStatus(), f.getCombustivelRestante());
        }
        System.out.println("Relatório dos Satélites:");
        for (Satelite s : satelites) {
            System.out.printf("Satélite: %s | Status: %s | Energia: %.1f%% | Condição: %s%n",
                    s.getNome(), s.getStatus(), s.getEnergia(), s.getCondicao());
        }
    }

    public void mensagem() {
        for (Satelite s : satelites) {
            s.enviarDados("Mensagem da missão espacial!");
        }
    }

    public List<Foguete> getFoguetes()   { return foguetes; }
    public List<Satelite> getSatelites() { return satelites; }

    private Foguete buscarFoguetePorNome(String nome) {
        for (Foguete f : foguetes) {
            if (f.getNome().equals(nome)) return f;
        }
        return null;
    }

    private Satelite buscarSatelitePorNome(String nome) {
        for (Satelite s : satelites) {
            if (s.getNome().equals(nome)) return s;
        }
        return null;
    }
}