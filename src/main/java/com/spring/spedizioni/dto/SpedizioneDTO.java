package com.spring.spedizioni.dto;

import java.util.ArrayList;
import java.util.List;

import com.spring.spedizioni.entity.Stato;

public class SpedizioneDTO {

    private int id;
    private DestinazioneDTO destinazione;
    private Stato stato;
    private List<ColloDTO> colli = new ArrayList<>();


    public SpedizioneDTO() {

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


    public List<ColloDTO> getColli() {
        return colli;
    }


    public void setColli(List<ColloDTO> colli) {
        this.colli = colli;
    }

    

    
    
}
