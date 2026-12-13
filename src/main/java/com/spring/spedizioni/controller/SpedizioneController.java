package com.spring.spedizioni.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.spedizioni.dto.ApriSpedizioneDTO;
import com.spring.spedizioni.dto.ColloDTO;
import com.spring.spedizioni.dto.DestinazioneDTO;
import com.spring.spedizioni.dto.RiepilogoDTO;
import com.spring.spedizioni.dto.SpedizioneDTO;
import com.spring.spedizioni.service.SpedizioneService;

@RestController
@RequestMapping(path = "/spedizioni")
public class SpedizioneController {

    @Autowired
    private SpedizioneService spedizioneService;

    @PostMapping
    public SpedizioneDTO apriSpedizione(@RequestBody ApriSpedizioneDTO richiesta){
       return spedizioneService.apriSpedizione(richiesta.getIdDestinazione());
    }

    @PostMapping("/{idSpedizione}/colli")
    public SpedizioneDTO aggiungiCollo(@PathVariable int idSpedizione, @RequestBody ColloDTO collo){
       return spedizioneService.aggiungiCollo(idSpedizione, collo);
    }

    @GetMapping("/{idSpedizione}/riepilogo")
    public RiepilogoDTO riepilogoSpedizione(@PathVariable int idSpedizione){
        return spedizioneService.riepilogoSpedizione(idSpedizione);
    }
    
}
