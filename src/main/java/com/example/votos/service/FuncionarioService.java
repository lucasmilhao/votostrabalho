package com.example.votos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.votos.dto.funcionario.FuncionarioRequestDTO;
import com.example.votos.exceptions.FuncionarioExistenteException;
import com.example.votos.exceptions.FuncionarioNaoEncontradoException;
import com.example.votos.model.Funcionario;
import com.example.votos.repository.FuncionarioRepository;

@Service
public class FuncionarioService {
    
    @Autowired
    private FuncionarioRepository funcionarioRepository;

    public Funcionario criarFuncionario(FuncionarioRequestDTO request) {

        Optional<Funcionario> f = funcionarioRepository.findByNome(request.nome());

        if(f.isPresent()) throw new FuncionarioExistenteException();

        Funcionario funcionario = new Funcionario(request);

        funcionarioRepository.save(funcionario);

        return funcionario;
    }

    public List<Funcionario> getTodoFuncionarios() {
        return funcionarioRepository.findAll();
    }

    public Funcionario getFuncionarioPorId(String idUsuario) {
        String mensagem = "Funcionario com id: " + idUsuario + " não existe";
        return funcionarioRepository.findById(idUsuario).orElseThrow(() -> new FuncionarioNaoEncontradoException(mensagem));
    }


    public Funcionario getFuncionarioPorNome(String nomeFuncionario) {
        return funcionarioRepository.findByNome(nomeFuncionario).orElseThrow(() -> new FuncionarioNaoEncontradoException());
    }

}
