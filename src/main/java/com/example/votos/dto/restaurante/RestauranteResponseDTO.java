package com.example.votos.dto.restaurante;

import com.example.votos.model.Restaurante;

public record RestauranteResponseDTO(String idRestaurante, String nome) {
    public RestauranteResponseDTO(Restaurante r) {
        this(r.getIdRestaurante(), r.getNome());
    }
}
