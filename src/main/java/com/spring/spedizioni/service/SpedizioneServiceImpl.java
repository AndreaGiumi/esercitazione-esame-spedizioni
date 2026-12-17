package com.spring.spedizioni.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.spedizioni.dao.DAODestinazione;
import com.spring.spedizioni.dao.DAOSpedizione;
import com.spring.spedizioni.dto.ColloDTO;
import com.spring.spedizioni.dto.ElencoSpedizioniDTO;
import com.spring.spedizioni.dto.RiepilogoDTO;
import com.spring.spedizioni.dto.SpedizioneDTO;
import com.spring.spedizioni.entity.Destinazione;
import com.spring.spedizioni.entity.Spedizione;
import com.spring.spedizioni.entity.Stato;
import com.spring.spedizioni.mapper.MapperCollo;
import com.spring.spedizioni.mapper.MapperElencoSpedizioni;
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
            throw new OperazioneNonConsentitaException("Non puoi aggiungere colli ad una spedizione chiusa");
        }

        if(collo.getPeso() <= 0){
            throw new RichiestaNonValidaException("Il peso del collo deve essere maggiore di zero");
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

    @Override
    public SpedizioneDTO chiudiSpedizione(int idSpedizione, Stato stato) {
        Spedizione spedizione = daoSpedizione.getSpedizioneById(idSpedizione);

        if(stato != Stato.CHIUSA){
            throw new RichiestaNonValidaException("L'unico stato ammesso è CHIUSA");
        }

        if(spedizione.getColli().isEmpty()){
            throw new OperazioneNonConsentitaException("Non puoi chiudere una spedizione vuota!");
        }

        spedizione.setStato(Stato.CHIUSA);
        daoSpedizione.insert(spedizione);

        return  MapperSpedizione.daSpedizioneASpedizioneDTO(spedizione);
    }

    @Override
    public void eliminaSpedizione(int idSpedizione) {
        Spedizione spedizione = daoSpedizione.getSpedizioneById(idSpedizione);

        if(spedizione.getStato() == Stato.CHIUSA){
            throw new OperazioneNonConsentitaException("Non puoi eliminare una spedizione chiusa!");
        }

        daoSpedizione.delete(idSpedizione);
    }

    @Override
    public List<ElencoSpedizioniDTO> elencoSpedizioni(Stato stato) {
        return daoSpedizione.getAllSpedizioni().stream()
        .filter(s -> stato == null || s.getStato() == stato)
        .sorted(Comparator.comparingInt(Spedizione::getId))
        .map(MapperElencoSpedizioni::daSpedizioneAElencoSpedizioniDTO)
        .toList();
    }


}
