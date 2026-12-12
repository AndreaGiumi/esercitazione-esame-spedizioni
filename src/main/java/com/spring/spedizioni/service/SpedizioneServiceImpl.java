package com.spring.spedizioni.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.spedizioni.dao.DAODestinazione;
import com.spring.spedizioni.dao.DAOSpedizione;
import com.spring.spedizioni.dto.ColloDTO;
import com.spring.spedizioni.dto.RiepilogoDTO;
import com.spring.spedizioni.dto.SpedizioneDTO;
import com.spring.spedizioni.entity.Destinazione;
import com.spring.spedizioni.entity.Spedizione;
import com.spring.spedizioni.entity.Stato;
import com.spring.spedizioni.mapper.MapperCollo;
import com.spring.spedizioni.mapper.MapperRiepilogo;
import com.spring.spedizioni.mapper.MapperSpedizione;

@Service 
public class SpedizioneServiceImpl implements SpedizioneService {

    @Autowired 
    private DAOSpedizione daoSpedizione;

    @Autowired 
    private DAODestinazione daoDestinazione;

    @Override
    public SpedizioneDTO apriSpedizione(int idDestinazione) {
        Destinazione  destinazione = daoDestinazione.getDestinazioneById(idDestinazione);

        Spedizione spedizione = daoSpedizione.insert(new Spedizione(destinazione));

        return MapperSpedizione.daSpedizioneASpedizioneDTO(spedizione);
    }

    @Override
    public SpedizioneDTO aggiungiCollo(int idSpedizione, ColloDTO collo) {
        Spedizione spedizione = daoSpedizione.getSpedizioneById(idSpedizione);
        
        if(spedizione.getStato() == Stato.CHIUSA){
            throw new RuntimeException("Non puoi aggiungere colli ad una spedizione chiusa");
        }

        if(collo.getPeso() <= 0){
            throw new RuntimeException("Il peso del collo deve essere maggiore di zero");
        }

        spedizione.getColli().add(MapperCollo.daColloDTOACollo(collo));

        daoSpedizione.insert(spedizione);
        return MapperSpedizione.daSpedizioneASpedizioneDTO(spedizione);
    }

    @Override
    public RiepilogoDTO riepilogoSpedizione(int idSpedizione) {
        Spedizione spedizione = daoSpedizione.getSpedizioneById(idSpedizione);

        return MapperRiepilogo.daSpedizioneARiepilogoDTO(spedizione);
    }

}
