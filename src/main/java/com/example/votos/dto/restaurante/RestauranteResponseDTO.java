package com.example.votos.dto.restaurante;

import com.example.votos.model.Restaurante;

public record RestauranteResponseDTO(String id, String nome) {
    public RestauranteResponseDTO(Restaurante r) {
        this(r.getId(), r.getNome());
    }
}
