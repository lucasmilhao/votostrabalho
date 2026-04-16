package com.example.votos.dto.funcionario;

import com.example.votos.model.Funcionario;

public record FuncionarioResponseDTO (String id, String nome) {
    public FuncionarioResponseDTO(Funcionario f) {
        this(f.getId(), f.getNome());
    }
}
