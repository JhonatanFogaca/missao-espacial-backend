package com.missaoespacial.model;

import lombok.Getter;

@Getter
public class Satelite {
    private String nome;
    private float massa;
    private String orbitaAlvo;
    private float energia;
    private String status;
    private String condicao;

    public Satelite() {}

    public Satelite(String nome, float massa, String orbitaAlvo) {
        this.nome = nome;
        this.massa = massa;
        this.orbitaAlvo = orbitaAlvo;
        this.energia = 100.0f;
        this.status = "Em solo";
        this.condicao = "Fechado - Aguardando Abertura";
    }

    public void ativarPaineis() {
        energia = Math.min(100.0f, energia + 25);
    }

    public boolean abrirSatelite() {
        if (energia >= 100.0f) {
            this.condicao = "Aberto - Em funcionamento";
            return true;
        }
        return false;
    }

    public boolean enviarDados(String mensagem) {
        if (!status.equals("Em órbita") || !condicao.equals("Aberto - Em funcionamento") || energia < 10) {
            return false;
        }
        return true;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCondicao(String condicao) {
        this.condicao = condicao;
    }

    public void setEnergia(float energia) {
        this.energia = energia;
    }
}
