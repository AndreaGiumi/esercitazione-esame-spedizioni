package com.spring.spedizioni.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.spring.spedizioni.entity.Destinazione;

@Repository 
public class DAODestinazioneImpl implements DAODestinazione {

    private Map<Integer, Destinazione> destinazioneMap = new HashMap<>();

    

    public DAODestinazioneImpl() {
        destinazioneMap.put(1, new Destinazione(1, "Roma"));
        destinazioneMap.put(2, new Destinazione(2, "Firenze"));
        destinazioneMap.put(3, new Destinazione(3, "Bologna"));

    }

    @Override
    public List<Destinazione> getAllDestinazioni() {
        return new ArrayList<>(destinazioneMap.values());
    }

    @Override
    public Destinazione getDestinazioneById(int idDestinazione) {
         Destinazione trovata = destinazioneMap.get(idDestinazione);

         if(trovata == null){
            throw new NonTrovatoException("Destinazione con id " + idDestinazione + " non trovata");
         }

         return trovata;
    }

}
