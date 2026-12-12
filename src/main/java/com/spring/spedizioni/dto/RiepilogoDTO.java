package com.spring.spedizioni.dto;

/**
 * RiepilogoDTO
 */
public class RiepilogoDTO {
    private int id;
    private int numeroColli;
    private int totPesoInGrammi;

    
    public RiepilogoDTO() {
    }


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public int getNumeroColli() {
        return numeroColli;
    }


    public void setNumeroColli(int numeroColli) {
        this.numeroColli = numeroColli;
    }


    public int getTotPesoInGrammi() {
        return totPesoInGrammi;
    }


    public void setTotPesoInGrammi(int totPesoInGrammi) {
        this.totPesoInGrammi = totPesoInGrammi;
    }

    
    
}
