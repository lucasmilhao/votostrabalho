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

import com.example.votos.dto.funcionario.FuncionarioRequestDTO;
import com.example.votos.dto.funcionario.FuncionarioResponseDTO;
import com.example.votos.model.Funcionario;
import com.example.votos.service.FuncionarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {
    
    @Autowired
    FuncionarioService service;

    @GetMapping
    public ResponseEntity<List<FuncionarioResponseDTO>> getTodosUsuarios() {
        List<FuncionarioResponseDTO> listaFuncionarios = service.getTodoFuncionarios().stream()
        .map(FuncionarioResponseDTO::new).toList();

        return ResponseEntity.ok(listaFuncionarios);
    }

    @GetMapping("id/{idFuncionario}")
    public ResponseEntity<FuncionarioResponseDTO> getFuncionarioPorId(@PathVariable String idFuncionario) {
        Funcionario f = service.getFuncionarioPorId(idFuncionario);

        return ResponseEntity.ok(new FuncionarioResponseDTO(f));
    }

    @GetMapping("nome/{nomeFuncionario}")
    public ResponseEntity<FuncionarioResponseDTO> getFuncionarioPorNome(@PathVariable String nomeFuncionario) {
        Funcionario f = service.getFuncionarioPorNome(nomeFuncionario);

        return ResponseEntity.ok(new FuncionarioResponseDTO(f));
    }

    @PostMapping
    public ResponseEntity<FuncionarioResponseDTO> cadastrarUsuario(@RequestBody @Valid FuncionarioRequestDTO data) {
        Funcionario f = service.criarFuncionario(data);

        return ResponseEntity.ok(new FuncionarioResponseDTO(f));
    }

}
