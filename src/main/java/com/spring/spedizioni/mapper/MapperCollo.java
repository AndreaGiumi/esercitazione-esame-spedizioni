package com.spring.spedizioni.mapper;

import com.spring.spedizioni.dto.ColloDTO;
import com.spring.spedizioni.entity.Collo;

public class MapperCollo {
    public static ColloDTO daColloAColloDTO(Collo collo){
        ColloDTO dto = new ColloDTO();

        dto.setId(collo.getId());
        dto.setDescrizione(collo.getDescrizione());
        dto.setPeso(collo.getPeso());

        return dto;
    }

    public static Collo daColloDTOACollo(ColloDTO dto){
        return new Collo(dto.getDescrizione(), dto.getPeso());
    }
}
