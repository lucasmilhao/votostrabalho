package com.example.votos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.votos.dto.restaurante.RestauranteRequestDTO;
import com.example.votos.dto.restaurante.RestauranteResponseDTO;
import com.example.votos.model.Restaurante;
import com.example.votos.service.RestauranteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/restaurante")
public class RestauranteController {
    
    @Autowired
    private RestauranteService service;

    @GetMapping
    public ResponseEntity<List<RestauranteResponseDTO>> getTodosRestaurantes() {
        List<RestauranteResponseDTO> listaRestaurante = service.getTodosRestaurantes()
        .stream().map(RestauranteResponseDTO::new).toList();

        return ResponseEntity.ok(listaRestaurante);
    }

    @GetMapping("id/{idRestaurante}")
    public ResponseEntity<RestauranteResponseDTO> getRestaurantePorId(@PathVariable String idRestaurante) {
        Restaurante r = service.getRestauranteById(idRestaurante);

        return ResponseEntity.ok(new RestauranteResponseDTO(r));
    }

    @GetMapping("nome/{nomeRestaurante}")
    public ResponseEntity<RestauranteResponseDTO> getRestaurantePorNome(@PathVariable String nomeRestaurante) {
        Restaurante r = service.getRestaurantePorNome(nomeRestaurante);

        return ResponseEntity.ok(new RestauranteResponseDTO(r));
    }

    @PostMapping
    public ResponseEntity<RestauranteResponseDTO> registrarRestaurante(@RequestBody @Valid RestauranteRequestDTO request) {
        Restaurante r = service.criarRestaurante(request);

        return ResponseEntity.ok(new RestauranteResponseDTO(r));
    }

}
