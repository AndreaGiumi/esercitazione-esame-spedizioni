package com.spring.spedizioni.entity;

public class Collo {

    private int id;
    private String descrizione;
    private int peso;

    public Collo(String descrizione, int peso) {
        this.descrizione = descrizione;
        setPeso(peso);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }


    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }


    
    

}
