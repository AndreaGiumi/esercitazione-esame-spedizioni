package com.spring.spedizioni.service;

public class OperazioneNonConsentitaException extends RuntimeException{

    public OperazioneNonConsentitaException(String messaggio){
        super(messaggio);
    }
}
