package com.example.votos.exceptions;

public class RestauranteExistenteException extends RuntimeException{
    
    public RestauranteExistenteException() {
        super("Restaurante já existente!");
    }

    public RestauranteExistenteException(String message) {
        super(message);
    }
}