package com.example.votos.dto.voto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public record VotoRequestDTO(

    @NotNull
    LocalDate data,

    @NotNull
    String idFuncionario,

    @NotNull
    String idRestaurante

) {
    
}
