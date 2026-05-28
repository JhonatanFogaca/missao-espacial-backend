package com.missaoespacial.dto;

import lombok.Data;

@Data
public class SateliteRequest {
    private String nome;
    private float massa;
    private String orbitaAlvo;
}
