package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.ClasseDTO;
import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Classe;
import com.neduxapi.apinedux.entities.Ressources;
import com.neduxapi.apinedux.repositories.AnneeRepository;
import com.neduxapi.apinedux.repositories.ClasseRepository;
import com.neduxapi.apinedux.repositories.RessourcesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClasseService {

    @Autowired
    private ClasseRepository classeRepository;
    @Autowired
    private AnneeRepository anneeRepository;
    @Autowired
    private RessourcesRepository ressourcesRepository;

    public List<Classe> findAll() { return classeRepository.findAll(); }

    public List<Classe> findAllByEtab(Integer idEtab) {
        return classeRepository.findByEtablissement_IdEtablissement(idEtab);
    }

    public Classe findById(Integer id) { return classeRepository.findById(id).orElse(null); }

    public Classe save(Classe classe, Integer idEtab) {
        Annee anneeActive = anneeRepository.findByEstActiveTrue()
                .orElseThrow(() -> new RuntimeException("Aucune année scolaire active !"));

        if (classe.getIdClasse() == null &&
                classeRepository.existsByNomClasseAndAnneeAndEtablissement_IdEtablissement(classe.getNomClasse(), anneeActive, idEtab)) {
            throw new RuntimeException("La classe '" + classe.getNomClasse() + "' existe déjà dans cet établissement.");
        }

        classe.setAnnee(anneeActive);
        return classeRepository.save(classe);
    }

    public void deleteById(Integer id) { classeRepository.deleteById(id); }

    // --- LOGIQUE DES RESSOURCES PAR CLASSE ---

    public List<String> getRessourcesByClassName(String nomClasse, Integer idEtab) {
        Classe classe = classeRepository.findByNomClasseAndEtablissement_IdEtablissement(nomClasse, idEtab)
                .orElseThrow(() -> new RuntimeException("Classe introuvable dans votre établissement"));

        return classe.getRessources().stream().map(r -> r.getTitre()).toList();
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

    public List<ClasseDTO> getClassesByProf(Integer idProf) {
        List<Classe> classes = classeRepository.findClassesByProfId(idProf);

        return classes.stream()
                .map(c -> new ClasseDTO(c.getIdClasse(), c.getNomClasse(), c.getNiveau()))
                .collect(Collectors.toList());
    }
}