package com.example.votos.dto.restaurante;

import jakarta.validation.constraints.NotBlank;

public record RestauranteRequestDTO(
    @NotBlank
    String nome
) {
    
}
