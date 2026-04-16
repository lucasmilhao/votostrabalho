package com.example.votos.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.votos.model.Voto;

public interface VotosRepository extends JpaRepository<Voto, String> {
    Optional<Voto> findByFuncionarioIdFuncionario(String idFuncionario);
}
