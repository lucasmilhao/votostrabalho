package com.example.votos.infra;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.example.votos.dto.exception.ErroResponseDTO;
import com.example.votos.exceptions.FuncionarioExistenteException;
import com.example.votos.exceptions.FuncionarioNaoEncontradoException;
import com.example.votos.exceptions.RestauranteExistenteException;
import com.example.votos.exceptions.RestauranteNaoEncontradoException;
import com.example.votos.exceptions.VotoExistenteException;


@RestControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(FuncionarioExistenteException.class)
    private ResponseEntity<ErroResponseDTO> funcionarioExistente(FuncionarioExistenteException e) {
        return ResponseEntity.badRequest().body(new ErroResponseDTO(e.getMessage(), HttpStatus.BAD_REQUEST.toString()));
    }
    
    @ExceptionHandler(FuncionarioNaoEncontradoException.class)
    private ResponseEntity<ErroResponseDTO> funcionarioNaoEncontrado(FuncionarioNaoEncontradoException e) {
        return ResponseEntity.badRequest().body(new ErroResponseDTO(e.getMessage(), HttpStatus.BAD_REQUEST.toString()));
    }

    @ExceptionHandler(RestauranteExistenteException.class)
    private ResponseEntity<ErroResponseDTO> restauranteExistente(RestauranteExistenteException e) {
        return ResponseEntity.badRequest().body(new ErroResponseDTO(e.getMessage(), HttpStatus.BAD_REQUEST.toString()));
    }

    @ExceptionHandler(RestauranteNaoEncontradoException.class)
    private ResponseEntity<ErroResponseDTO> restauranteNaoEncontrado(RestauranteNaoEncontradoException e) {
        return ResponseEntity.badRequest().body(new ErroResponseDTO(e.getMessage(), HttpStatus.BAD_REQUEST.toString()));
    }
    
    @ExceptionHandler(VotoExistenteException.class)
    private ResponseEntity<ErroResponseDTO> votoExistente(VotoExistenteException e) {
        return ResponseEntity.badRequest().body(new ErroResponseDTO(e.getMessage(), HttpStatus.BAD_REQUEST.toString()));
    }


    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException e,
            HttpHeaders headers,
            HttpStatusCode statusCode,
            WebRequest request
    ) {
        Map<String, String> errors = new HashMap<>();

        e.getBindingResult().getFieldErrors().forEach(err -> {
            errors.put(err.getField(), err.getDefaultMessage());
        });

        return ResponseEntity.badRequest().body(errors);
    }
}