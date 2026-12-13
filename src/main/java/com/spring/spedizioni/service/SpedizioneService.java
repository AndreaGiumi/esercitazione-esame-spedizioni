package com.spring.spedizioni.service;

import java.util.List;

import com.spring.spedizioni.dto.ColloDTO;
import com.spring.spedizioni.dto.ElencoSpedizioniDTO;
import com.spring.spedizioni.dto.RiepilogoDTO;
import com.spring.spedizioni.dto.SpedizioneDTO;
import com.spring.spedizioni.entity.Stato;

public interface SpedizioneService {
    public SpedizioneDTO apriSpedizione(int idDestinazione);
    public SpedizioneDTO aggiungiCollo(int idSpedizione, ColloDTO collo);
    public RiepilogoDTO riepilogoSpedizione(int idSpedizione);
    public SpedizioneDTO chiudiSpedizione(int idSpedizione, Stato stato);
    public void eliminaSpedizione(int idSpedizione);
    public List<ElencoSpedizioniDTO> elencoSpedizioni(Stato stato);

}
