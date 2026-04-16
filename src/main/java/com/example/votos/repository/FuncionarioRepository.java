package com.example.votos.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.votos.model.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, String> {
    
    Optional<Funcionario> findByNome(String nome);

}
