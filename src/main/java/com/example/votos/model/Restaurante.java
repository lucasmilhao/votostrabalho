package com.example.votos.model;

import com.example.votos.dto.restaurante.RestauranteRequestDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "restaurante")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Restaurante {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_restaurante")
    private String idRestaurante;

    private String nome;


    public Restaurante(RestauranteRequestDTO request) {
        this.nome = request.nome();
    }
}
