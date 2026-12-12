package com.spring.spedizioni.entity;

public class Destinazione {

    
    private int id;
    private String citta;

    public Destinazione(int id, String citta) {
        this.id = id;
        this.citta = citta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCitta() {
        return citta;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }

    
    
}
