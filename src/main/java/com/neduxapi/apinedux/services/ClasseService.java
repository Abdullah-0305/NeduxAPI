package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Classe;
import com.neduxapi.apinedux.entities.Ressources;
import com.neduxapi.apinedux.repositories.AnneeRepository;
import com.neduxapi.apinedux.repositories.ClasseRepository;
import com.neduxapi.apinedux.repositories.RessourcesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClasseService {

    @Autowired
    private ClasseRepository classeRepository;
    @Autowired
    private AnneeRepository anneeRepository;
    @Autowired
    private RessourcesRepository ressourcesRepository;

    public List<Classe> findAll() { return classeRepository.findAll(); }

    public Classe findById(Integer id) { return classeRepository.findById(id).orElse(null); }

    public Classe save(Classe classe) {
        Annee anneeActive = anneeRepository.findByEstActiveTrue()
                .orElseThrow(() -> new RuntimeException("Aucune année scolaire active !"));

        // On ne vérifie l'existence que pour une nouvelle classe (ID nul)
        if (classe.getIdClasse() == null && classeRepository.existsByNomClasseAndAnnee(classe.getNomClasse(), anneeActive)) {
            throw new RuntimeException("La classe '" + classe.getNomClasse() + "' existe déjà.");
        }

        classe.setAnnee(anneeActive);
        return classeRepository.save(classe);
    }

    public void deleteById(Integer id) { classeRepository.deleteById(id); }

    // --- LOGIQUE DES RESSOURCES PAR CLASSE ---

    public List<String> getRessourcesByClassName(String nomClasse) {
        Classe classe = classeRepository.findByNomClasse(nomClasse)
                .orElseThrow(() -> new RuntimeException("Classe introuvable : " + nomClasse));

        return classe.getRessources().stream()
                .map(res -> res.getTitre())
                .toList();
    }

    @org.springframework.transaction.annotation.Transactional
    public void updateResources(String nomClasse, List<String> nomsRessources) {
        Classe classe = classeRepository.findByNomClasse(nomClasse)
                .orElseThrow(() -> new RuntimeException("Classe introuvable"));

        // On convertit les noms (Strings) en entités Ressources
        List<Ressources> nouvellesRessources = new java.util.ArrayList<>();
        for (String titre : nomsRessources) {
            ressourcesRepository.findByTitre(titre).ifPresent(nouvellesRessources::add);
        }

        classe.setRessources(nouvellesRessources);
        classeRepository.save(classe);
    }
}