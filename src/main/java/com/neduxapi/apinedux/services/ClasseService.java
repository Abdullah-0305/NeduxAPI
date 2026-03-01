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
        // 1. On cherche l'année active
        Annee anneeActive = anneeRepository.findByEstActiveTrue()
                .orElseThrow(() -> new RuntimeException("Aucune année scolaire active n'a été définie !"));

        // 2. Vérification d'unicité : existe-t-il déjà une classe avec ce nom pour CETTE année ?
        boolean exists = classeRepository.existsByNomClasseAndAnnee(classe.getNomClasse(), anneeActive);

        if (exists) {
            throw new RuntimeException("Une classe avec le nom '" + classe.getNomClasse() + "' existe déjà pour l'année scolaire en cours.");
        }

        // 3. On assigne l'année et on sauvegarde
        classe.setAnnee(anneeActive);
        return classeRepository.save(classe);
    }

    public void deleteById(Integer id) {
        classeRepository.deleteById(id);
    }
}
