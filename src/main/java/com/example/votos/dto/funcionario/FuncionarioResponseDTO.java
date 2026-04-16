package com.example.votos.dto.funcionario;

import com.example.votos.model.Funcionario;

public record FuncionarioResponseDTO (String idFuncionario, String nome) {
    public FuncionarioResponseDTO(Funcionario f) {
        this(f.getIdFuncionario(), f.getNome());
    }
}
