package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Filiere;
import com.neduxapi.apinedux.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FiliereService {

    @Autowired
    private FiliereRepository filiereRepository;

    public List<Filiere> findAll() {
        return filiereRepository.findAll();
    }

    public Filiere findById(Integer id) {
        return filiereRepository.findById(id).orElse(null);
    }

    public Filiere save(Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    public void deleteById(Integer id) {
        filiereRepository.deleteById(id);
    }

    public List<Filiere> findByEtablissement(Integer idEtablissement){
        return filiereRepository.findByEtablissement_IdEtablissement(idEtablissement);
    }
}
