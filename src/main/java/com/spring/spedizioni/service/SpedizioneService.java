package com.spring.spedizioni.service;

import java.util.List;

import com.spring.spedizioni.dto.ColloDTO;
import com.spring.spedizioni.dto.RiepilogoDTO;
import com.spring.spedizioni.dto.SpedizioneDTO;

public interface SpedizioneService {
    public SpedizioneDTO apriSpedizione(int idDestinazione);
    public SpedizioneDTO aggiungiCollo(int idSpedizione, ColloDTO collo);
    public RiepilogoDTO riepilogoSpedizione(int idSpedizione);
}
