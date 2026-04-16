package com.example.votos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.votos.dto.voto.VotoRequestDTO;
import com.example.votos.dto.voto.VotoResponseDTO;
import com.example.votos.model.Voto;
import com.example.votos.service.VotoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/votos")
public class VotoController {
    
    @Autowired
    private VotoService service;

    @GetMapping
    public ResponseEntity<List<VotoResponseDTO>> getTodosVotos() {
        List<VotoResponseDTO> listaVotos = service.getTodosVotos()
        .stream().map(VotoResponseDTO::new).toList();

        return ResponseEntity.ok(listaVotos);
    }

    @PostMapping
    public ResponseEntity<VotoResponseDTO> criarVoto(@RequestBody @Valid VotoRequestDTO request) {
        Voto v = service.criarVoto(request);

        return ResponseEntity.ok(new VotoResponseDTO(v));
    }


}
