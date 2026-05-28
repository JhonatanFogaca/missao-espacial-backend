package com.missaoespacial.dto;

import lombok.Data;

@Data
public class FogueteRequest {
    private String nome;
    private float combustivelRestante;
    private float cargaMaxima;
}
