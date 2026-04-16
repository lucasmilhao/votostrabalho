package com.example.votos.dto.funcionario;

import jakarta.validation.constraints.NotBlank;

public record FuncionarioRequestDTO(

    @NotBlank
    String nome

) {
    
}
