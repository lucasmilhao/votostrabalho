package com.example.votos.exceptions;

public class RestauranteNaoEncontradoException extends RuntimeException{
    
    public RestauranteNaoEncontradoException() {
        super("Restaurante não pode ser encontrado!");
    }

    public RestauranteNaoEncontradoException(String message) {
        super(message);
    }

}
