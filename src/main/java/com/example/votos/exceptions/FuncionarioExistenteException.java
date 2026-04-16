package com.example.votos.exceptions;

public class FuncionarioExistenteException extends RuntimeException {
    
    public FuncionarioExistenteException() {
        super("Funcionario já existe!");
    }
    
    public FuncionarioExistenteException(String message) {
        super(message);
    }

}
