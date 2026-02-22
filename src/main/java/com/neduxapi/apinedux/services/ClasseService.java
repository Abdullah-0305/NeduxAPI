package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Classe;
import com.neduxapi.apinedux.repositories.AnneeRepository;
import com.neduxapi.apinedux.repositories.ClasseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClasseService {

    @Autowired
    private ClasseRepository classeRepository;

    @Autowired
    private AnneeRepository anneeRepository;

    public List<Classe> findAll() {
        return classeRepository.findAll();
    }

    public Classe findById(Integer id) {
        return classeRepository.findById(id).orElse(null);
    }

    public Classe save(Classe classe) {
        // On cherche l'année active en base
        Annee anneeActive = anneeRepository.findByEstActiveTrue()
                .orElseThrow(() -> new RuntimeException("Aucune année scolaire active n'a été définie !"));

        // On l'assigne à la classe avant de sauvegarder
        classe.setAnnee(anneeActive);

        return classeRepository.save(classe);
    }

    public void deleteById(Integer id) {
        classeRepository.deleteById(id);
    }
}
