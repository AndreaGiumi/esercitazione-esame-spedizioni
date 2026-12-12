package com.spring.spedizioni.dao;

import java.util.List;

import com.spring.spedizioni.entity.Spedizione;

public interface DAOSpedizione {

    public Spedizione insert(Spedizione spedizione);
    public Spedizione delete(int idSpedizione);
    public List<Spedizione> getAllSpedizioni();
    public Spedizione getSpedizioneById(int idSpedizione);
}
