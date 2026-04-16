package com.example.votos.exceptions;

public class FuncionarioNaoEncontradoException extends RuntimeException {
    
    public FuncionarioNaoEncontradoException() {
        super("Funcionario não encontrado!");
    }

    public FuncionarioNaoEncontradoException(String message) {
        super(message);
    }
}
