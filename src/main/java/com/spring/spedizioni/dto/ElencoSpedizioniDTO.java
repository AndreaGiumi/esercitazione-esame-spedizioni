package com.spring.spedizioni.dto;

import com.spring.spedizioni.entity.Stato;

/**
 * ElencoSpedizioniDTO
 */
public class ElencoSpedizioniDTO {

    private int id;
    private DestinazioneDTO destinazione;
    private Stato stato;

    
    public ElencoSpedizioniDTO() {
    }


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public DestinazioneDTO getDestinazione() {
        return destinazione;
    }


    public void setDestinazione(DestinazioneDTO destinazione) {
        this.destinazione = destinazione;
    }


    public Stato getStato() {
        return stato;
    }


    public void setStato(Stato stato) {
        this.stato = stato;
    }

    
}
