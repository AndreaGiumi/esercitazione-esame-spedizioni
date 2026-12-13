package com.spring.spedizioni.dao;

public class NonTrovatoException extends RuntimeException{

    public NonTrovatoException(String messaggio){
        super(messaggio);
    }

}
