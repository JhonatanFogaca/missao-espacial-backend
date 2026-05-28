package com.missaoespacial.model;

import lombok.Getter;

@Getter
public class Foguete {
    private String nome;
    private float combustivelRestante;
    private float cargaMaxima;
    private String status;
    private Satelite sateliteCarregado;

    public Foguete() {}

    public Foguete(String nome, float combustivelRestante, float cargaMaxima) {
        this.nome = nome;
        this.combustivelRestante = combustivelRestante;
        this.cargaMaxima = cargaMaxima;
        this.status = "Pronto";
    }

    public void abastecer(float quantidade) {
        if (quantidade > 0) {
            this.combustivelRestante += quantidade;
        }
    }

    public boolean lancar() {
        if (combustivelRestante < 50) {
            status = "Falha";
            return false;
        }
        if (sateliteCarregado == null) {
            return false;
        }
        combustivelRestante -= 60;
        status = "Em órbita";
        sateliteCarregado.setStatus("Em órbita");
        return true;
    }

    public void setSateliteCarregado(Satelite satelite) {
        this.sateliteCarregado = satelite;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
