package com.spring.spedizioni.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.spring.spedizioni.entity.Collo;
import com.spring.spedizioni.entity.Spedizione;
@Repository 
public class DAOSpedizioneImpl implements DAOSpedizione {

    private Map<Integer, Spedizione> spedizioniMap = new HashMap<>();
    private int ultimoIdSpedizione = 0;
    private int ultimoIdCollo = 0;

    @Override
    public Spedizione insert(Spedizione spedizione) {

        if(spedizione.getId() == 0) {
            ultimoIdSpedizione++;
            spedizione.setId(ultimoIdSpedizione);
        }
        for(Collo c : spedizione.getColli()) {
            if(c.getId() == 0) {
                ultimoIdCollo++;
                c.setId(ultimoIdCollo);
            }
        }
        spedizioniMap.put(spedizione.getId(), spedizione);
        return spedizione;
    }

    @Override
    public Spedizione delete(int idSpedizione) {
        if(spedizioniMap.containsKey(idSpedizione)){
            return spedizioniMap.remove(idSpedizione);
        }else{
            throw new NonTrovatoException("Spedizione con id " + idSpedizione + " non trovata");
        }
    }

    @Override
    public List<Spedizione> getAllSpedizioni() {
        return new ArrayList<>(spedizioniMap.values());
    }

    @Override
    public Spedizione getSpedizioneById(int idSpedizione) {
        Spedizione trovata = spedizioniMap.get(idSpedizione);

        if(trovata == null){
            throw new NonTrovatoException("Spedizione con id " + idSpedizione + " non trovata");
        }
        return trovata;
    }

}
