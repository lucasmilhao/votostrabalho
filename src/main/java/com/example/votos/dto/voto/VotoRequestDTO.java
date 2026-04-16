package com.example.votos.dto.voto;

import jakarta.validation.constraints.NotNull;

public record VotoRequestDTO(
    @NotNull
    String idFuncionario,

    @NotNull
    String idRestaurante

) {
    
}
