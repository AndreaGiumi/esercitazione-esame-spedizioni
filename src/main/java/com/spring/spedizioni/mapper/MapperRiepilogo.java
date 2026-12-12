package com.spring.spedizioni.mapper;

import com.spring.spedizioni.dto.RiepilogoDTO;
import com.spring.spedizioni.entity.Spedizione;

public class MapperRiepilogo {
    public static RiepilogoDTO daSpedizioneARiepilogoDTO(Spedizione spedizione){
        RiepilogoDTO riepilogo = new RiepilogoDTO();

        riepilogo.setId(spedizione.getId());
        riepilogo.setNumeroColli(spedizione.getColli().size());
        riepilogo.setTotPesoInGrammi(spedizione.getColli().stream()
        .mapToInt(c -> c.getPeso())
        .sum());

        return riepilogo;
    }

}
