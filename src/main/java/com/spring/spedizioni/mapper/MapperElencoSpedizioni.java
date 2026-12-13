package com.spring.spedizioni.mapper;

import com.spring.spedizioni.dto.ElencoSpedizioniDTO;
import com.spring.spedizioni.entity.Spedizione;

public class MapperElencoSpedizioni {

    public static ElencoSpedizioniDTO daSpedizioneAElencoSpedizioniDTO(Spedizione spedizione){
        ElencoSpedizioniDTO elenco = new ElencoSpedizioniDTO();

        elenco.setId(spedizione.getId());
        elenco.setDestinazione(MapperDestinazione.daDestinazioneADestinazioneDTO(spedizione.getDestinazione()));
        elenco.setStato(spedizione.getStato());

        return elenco;
    }
}
