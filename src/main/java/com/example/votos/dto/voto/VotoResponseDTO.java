package com.example.votos.dto.voto;

import java.time.LocalDate;

import com.example.votos.model.Funcionario;
import com.example.votos.model.Restaurante;
import com.example.votos.model.Voto;

public record VotoResponseDTO(String idVoto, LocalDate data, Funcionario funcionario, Restaurante restaurante) {
    public VotoResponseDTO(Voto v) {
        this(v.getIdVoto(), v.getData(), v.getFuncionario(), v.getRestaurante());
    }
}
