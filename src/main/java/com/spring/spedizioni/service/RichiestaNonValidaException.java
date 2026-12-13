package com.spring.spedizioni.service;

public class RichiestaNonValidaException extends RuntimeException {

    public RichiestaNonValidaException(String messaggio){
        super(messaggio);
    }
}
