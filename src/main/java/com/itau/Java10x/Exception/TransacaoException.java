package com.itau.Java10x.Exception;

public class TransacaoException extends RuntimeException {
    public TransacaoException(String message) {
        super(message);
    }
}
