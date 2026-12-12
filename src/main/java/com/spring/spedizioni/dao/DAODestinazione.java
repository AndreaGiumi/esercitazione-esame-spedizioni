package com.spring.spedizioni.dao;

import java.util.List;

import com.spring.spedizioni.entity.Destinazione;

public interface DAODestinazione {
    public List<Destinazione> getAllDestinazioni();
    public Destinazione getDestinazioneById(int idDestinazione);
}
