package com.spring.spedizioni.mapper;

import java.util.ArrayList;
import java.util.stream.Collectors;

import com.spring.spedizioni.dto.SpedizioneDTO;
import com.spring.spedizioni.entity.Spedizione;

public class MapperSpedizione {
    public static SpedizioneDTO daSpedizioneASpedizioneDTO(Spedizione spedizione){
        SpedizioneDTO dto = new SpedizioneDTO();

        dto.setId(spedizione.getId());
        dto.setDestinazione(MapperDestinazione.daDestinazioneADestinazioneDTO(spedizione.getDestinazione()));
        dto.setColli(spedizione.getColli()
        .stream()
        .map(MapperCollo::daColloAColloDTO)
        .collect(Collectors.toCollection(ArrayList::new)));
        dto.setStato(spedizione.getStato());
        return dto;

    }
}
