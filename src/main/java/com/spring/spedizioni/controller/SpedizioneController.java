package com.spring.spedizioni.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.spring.spedizioni.dao.NonTrovatoException;
import com.spring.spedizioni.dto.ApriSpedizioneDTO;
import com.spring.spedizioni.dto.CambiaStatoDTO;
import com.spring.spedizioni.dto.ColloDTO;
import com.spring.spedizioni.dto.ElencoSpedizioniDTO;
import com.spring.spedizioni.dto.RiepilogoDTO;
import com.spring.spedizioni.dto.SpedizioneDTO;
import com.spring.spedizioni.entity.Stato;
import com.spring.spedizioni.service.OperazioneNonConsentitaException;
import com.spring.spedizioni.service.RichiestaNonValidaException;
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
    @PatchMapping("/{idSpedizione}")
    public SpedizioneDTO chiudiSpedizione(@PathVariable int idSpedizione, @RequestBody CambiaStatoDTO richiesta){
        return spedizioneService.chiudiSpedizione(idSpedizione, richiesta.getStato());
    }
    @DeleteMapping("/{idSpedizione}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminaSpedizione(@PathVariable int idSpedizione){
        spedizioneService.eliminaSpedizione(idSpedizione);
    }
    @GetMapping
    public List<ElencoSpedizioniDTO> elencoSpedizioni(@RequestParam(required = false) Stato stato){
        return spedizioneService.elencoSpedizioni(stato);
    }

    // --------------------------- gestione errori -----------------------------------
    @ExceptionHandler(NonTrovatoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)               // 404
    public Map<String, String> gestisciNonTrovato(NonTrovatoException e){
        return Map.of("errore", e.getMessage());
    }

    @ExceptionHandler(RichiestaNonValidaException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)            // 400
    public Map<String, String> gestisciNonValida(RichiestaNonValidaException e){
        return  Map.of("errore", e.getMessage());
    }

    @ExceptionHandler(OperazioneNonConsentitaException.class)
    @ResponseStatus(HttpStatus.CONFLICT)                // 409
    public Map<String, String> gestisciConflitto(OperazioneNonConsentitaException e){
        return  Map.of("errore", e.getMessage());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)            // 400
    public Map<String, String> gestisciParametroNonValido(MethodArgumentTypeMismatchException e){
        return Map.of("errore", "Valore non valido per il parametro: " + e.getName());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)            // 400
    public Map<String, String> gestisciBodyNonValido(HttpMessageNotReadableException e){
        return Map.of("errore", "Corpo della richiesta non valido o stato non ammesso");
    }
}
