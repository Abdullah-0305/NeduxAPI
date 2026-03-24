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
import org.springframework.transaction.annotation.Transactional;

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

    private ClasseDTO mapToDTO(Classe c) {
        return new ClasseDTO(c.getIdClasse(), c.getNomClasse(), c.getNiveau());
    }

    public List<ClasseDTO> findAllByEtab(Integer idEtab) {
        return classeRepository.findByEtablissement_IdEtablissement(idEtab)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public ClasseDTO save(Classe classe, Integer idEtab) {
        Annee anneeActive = anneeRepository.findByEstActiveTrue()
                .orElseThrow(() -> new RuntimeException("Aucune année scolaire active !"));

        if (classe.getIdClasse() == null &&
                classeRepository.existsByNomClasseAndAnneeAndEtablissement_IdEtablissement(classe.getNomClasse(), anneeActive, idEtab)) {
            throw new RuntimeException("La classe '" + classe.getNomClasse() + "' existe déjà.");
        }

        classe.setAnnee(anneeActive);
        Classe saved = classeRepository.save(classe);
        return mapToDTO(saved);
    }

    public List<ClasseDTO> getClassesByProf(Integer idProf) {
        return classeRepository.findClassesByProfId(idProf)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<String> getRessourcesByClassName(String nomClasse, Integer idEtab) {
        Classe classe = classeRepository.findByNomClasseAndEtablissement_IdEtablissement(nomClasse, idEtab)
                .orElseThrow(() -> new RuntimeException("Classe introuvable"));
        return classe.getRessources().stream().map(Ressources::getTitre).toList();
    }

    @Transactional
    public void updateResources(String nomClasse, List<String> nomsRessources) {
        Classe classe = classeRepository.findByNomClasse(nomClasse)
                .orElseThrow(() -> new RuntimeException("Classe introuvable"));

        List<Ressources> nouvellesRessources = new java.util.ArrayList<>();
        for (String titre : nomsRessources) {
            ressourcesRepository.findByTitre(titre).ifPresent(nouvellesRessources::add);
        }
        classe.setRessources(nouvellesRessources);
        classeRepository.save(classe);
    }

    // --- CORRECTION DU DELETE ---
    @Transactional
    public void deleteById(Integer id) {
        if(classeRepository.existsById(id)) {
            // On purge les deux tables de jointure liées à la classe
            classeRepository.deleteLiensRessources(id);
            classeRepository.deleteLiensDevoirs(id);
            // On supprime la classe (ce qui supprimera aussi les cours et notes liés via Cascade)
            classeRepository.deleteById(id);
        }
    }

    public List<ClasseDTO> getClassesByProfAndRessource(Integer idProf, Integer idRessource) {
        return classeRepository.findClassesByProfIdAndRessourceId(idProf, idRessource)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }
}