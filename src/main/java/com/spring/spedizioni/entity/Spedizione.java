package com.spring.spedizioni.entity;

import java.util.ArrayList;
import java.util.List;

public class Spedizione {

    private int id;
    private Destinazione destinazione;
    private Stato stato = Stato.APERTA;
    private List<Collo> colli = new ArrayList<>();

    
    public Spedizione(Destinazione destinazione) {
        this.destinazione = destinazione;

    }


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }
    

    public Destinazione getDestinazione() {
        return destinazione;
    }


    public void setDestinazione(Destinazione destinazione) {
        this.destinazione = destinazione;
    }


    public Stato getStato() {
        return stato;
    }


    public void setStato(Stato stato) {
        this.stato = stato;
    }


    public List<Collo> getColli() {
        return colli;
    }




    


}
