package com.example.votos.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.votos.dto.voto.VotoRequestDTO;
import com.example.votos.exceptions.FuncionarioNaoEncontradoException;
import com.example.votos.exceptions.RestauranteNaoEncontradoException;
import com.example.votos.exceptions.VotoExistenteException;
import com.example.votos.model.Funcionario;
import com.example.votos.model.Restaurante;
import com.example.votos.model.Voto;
import com.example.votos.repository.FuncionarioRepository;
import com.example.votos.repository.RestauranteRepository;
import com.example.votos.repository.VotosRepository;

@Service
public class VotoService {
    
    @Autowired
    private VotosRepository votosRepository;

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Autowired
    private RestauranteRepository restauranteRepository;

    public Voto criarVoto(VotoRequestDTO request) {
        Optional<Voto> v = votosRepository.findByFuncionarioIdFuncionario(request.idFuncionario());
        

        if(v.isPresent() &&
            v.get().getData().compareTo(LocalDate.now()) >= 0 ) throw new VotoExistenteException();

        Funcionario f = funcionarioRepository.findById(request.idFuncionario()).orElseThrow(() -> new FuncionarioNaoEncontradoException());
        Restaurante r = restauranteRepository.findById(request.idRestaurante()).orElseThrow(() -> new RestauranteNaoEncontradoException());

        Voto voto = new Voto();
        voto.setFuncionario(f);
        voto.setRestaurante(r);
        voto.setData(LocalDate.now());

        votosRepository.save(voto);

        return voto;
    }

    public List<Voto> getTodosVotos() {
        return votosRepository.findAll();
    }

}
