package com.example.votos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.votos.dto.restaurante.RestauranteRequestDTO;
import com.example.votos.exceptions.RestauranteExistenteException;
import com.example.votos.exceptions.RestauranteNaoEncontradoException;
import com.example.votos.model.Restaurante;
import com.example.votos.repository.RestauranteRepository;

@Service
public class RestauranteService {
    
    @Autowired
    private RestauranteRepository restauranteRepository;

    public Restaurante criarRestaurante(RestauranteRequestDTO request) {

        Optional<Restaurante> r = restauranteRepository.findByNome(request.nome());

        if(r.isPresent()) throw new RestauranteExistenteException();

        Restaurante restaurante = new Restaurante(request);

        restauranteRepository.save(restaurante);

        return restaurante;

    }
    
    public List<Restaurante> getTodosRestaurantes() {
        return restauranteRepository.findAll();
    }

    public Restaurante getRestauranteById(String idRestaurante) {
        return restauranteRepository.findById(idRestaurante).orElseThrow(() -> new RestauranteNaoEncontradoException());
    }

    public Restaurante getRestaurantePorNome(String nomeRestaurante) {
        return restauranteRepository.findByNome(nomeRestaurante).orElseThrow(() -> new RestauranteNaoEncontradoException());
    }
}
