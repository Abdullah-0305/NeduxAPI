package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Ressources;
import com.neduxapi.apinedux.repositories.RessourcesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RessourcesService {

    @Autowired
    private RessourcesRepository ressourcesRepository;

    public List<Ressources> findAll() {
        return ressourcesRepository.findAll();
    }

    public Ressources findById(Integer id) {
        return ressourcesRepository.findById(id).orElse(null);
    }

    public Ressources save(Ressources ressources) {
        return ressourcesRepository.save(ressources);
    }

    public void deleteById(Integer id) {
        ressourcesRepository.deleteById(id);
    }

    public List<Ressources> findByFiliere(Integer idFiliere){
        return ressourcesRepository.findByFiliere_IdFiliere(idFiliere);
    }
}
