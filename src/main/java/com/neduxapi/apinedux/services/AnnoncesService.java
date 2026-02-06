package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Annonces;
import com.neduxapi.apinedux.repositories.AnnoncesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AnnoncesService {

    @Autowired
    private AnnoncesRepository annoncesRepository;

    public List<Annonces> findAll() { return  annoncesRepository.findAll(); }

    public  Annonces findById(Integer id) { return  annoncesRepository.findById(id).orElse(null); }

    public Annonces save(Annonces annonces) {
        return annoncesRepository.save(annonces);
    }

    public void deleteById(Integer id) {
        annoncesRepository.deleteById(id);
    }

    public List<Annonces> findActiveAnnonces() {
        return annoncesRepository.findByDateExpirationAfterOrDateExpirationIsNull(LocalDate.now());
    }
}
