package com.spring.spedizioni.mapper;

import com.spring.spedizioni.dto.DestinazioneDTO;
import com.spring.spedizioni.entity.Destinazione;

public class MapperDestinazione {
    public static DestinazioneDTO daDestinazioneADestinazioneDTO(Destinazione destinazione){
        DestinazioneDTO dto = new DestinazioneDTO();

        dto.setId(destinazione.getId());
        dto.setCitta(destinazione.getCitta());

        return dto;
    }
}
