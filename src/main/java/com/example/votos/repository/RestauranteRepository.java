package com.example.votos.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.votos.model.Restaurante;

public interface RestauranteRepository extends JpaRepository<Restaurante, String> {
    
    Optional<Restaurante> findByNome(String nome);

}
