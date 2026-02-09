package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Etablissement;
import com.neduxapi.apinedux.repositories.EtablissementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EtablissementService {

    @Autowired
    private EtablissementRepository etablissementRepository;

    public List<Etablissement> findAll() {
        return etablissementRepository.findAll();
    }

    public Etablissement findById(Integer id) {
        return etablissementRepository.findById(id).orElse(null);
    }

    public Etablissement save(Etablissement etablissement) {
        return etablissementRepository.save(etablissement);
    }

    public void deleteById(Integer id) {
        etablissementRepository.deleteById(id);
    }
}