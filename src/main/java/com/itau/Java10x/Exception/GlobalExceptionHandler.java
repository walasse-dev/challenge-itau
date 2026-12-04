package com.itau.Java10x.Exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler extends RuntimeException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Void> tratarValidacao(MethodArgumentNotValidException exception) {
        return ResponseEntity.unprocessableContent().build();
    }

    @ExceptionHandler(TransacaoException.class)
    public ResponseEntity<Void> tratarTransacao(TransacaoException exception) {
        return ResponseEntity.unprocessableContent().build();
    }
}
