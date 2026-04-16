package com.example.votos.exceptions;

public class VotoExistenteException extends RuntimeException{
    
    public VotoExistenteException() {
        super("Voto já foi cadastrado!");
    }


}
