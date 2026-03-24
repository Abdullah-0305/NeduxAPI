package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.DevoirRequestDTO;
import com.neduxapi.apinedux.dto.DevoirResponseDTO;
import com.neduxapi.apinedux.entities.*;
import com.neduxapi.apinedux.repositories.*;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DevoirService {

    private final DevoirRepository devoirRepository;
    private final RessourcesRepository ressourcesRepository;
    private final ProfRepository profRepository;
    private final ClasseRepository classeRepository;

    public DevoirResponseDTO save(DevoirRequestDTO dto) {
        Devoir devoir = new Devoir();
        devoir.setTitre(dto.titre());
        devoir.setDescription(dto.description());
        devoir.setDateRendu(dto.dateRendu());

        devoir.setRessource(ressourcesRepository.findById(dto.idRessource()).orElseThrow());
        devoir.setProf(profRepository.findById(dto.idProf()).orElseThrow());

        List<Classe> classes = classeRepository.findAllById(dto.idsClasses());
        devoir.setClasses(classes);

        Devoir saved = devoirRepository.save(devoir);
        return convertToDTO(saved);
    }

    public List<DevoirResponseDTO> findByProf(Integer idProf) {
        return devoirRepository.findByProf_IdUtilisateurOrderByDateRenduAsc(idProf)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<DevoirResponseDTO> findByClasse(Integer idClasse, Integer idRessource) {
        List<Devoir> devoirs;
        if (idRessource != null) {
            devoirs = devoirRepository.findByClasses_IdClasseAndRessource_IdRessourcesOrderByDateRenduAsc(idClasse, idRessource);
        } else {
            devoirs = devoirRepository.findByClasses_IdClasseOrderByDateRenduAsc(idClasse);
        }
        return devoirs.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private DevoirResponseDTO convertToDTO(Devoir d) {
        return new DevoirResponseDTO(
                d.getIdDevoir(), d.getTitre(), d.getDescription(),
                d.getRessource() != null ? d.getRessource().getTitre() : "Matière inconnue",
                d.getProf() != null ? (d.getProf().getNom() + " " + d.getProf().getPrenom()) : "Professeur inconnu",
                d.getDateRendu(), d.getDatePublication(),
                d.getClasses() != null ?
                        d.getClasses().stream().map(Classe::getNomClasse).collect(Collectors.toList()) :
                        java.util.Collections.emptyList()
        );
    }

    @Transactional
    public DevoirResponseDTO update(Integer id, DevoirRequestDTO dto) {
        Devoir devoir = devoirRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Devoir non trouvé avec l'id : " + id));

        devoir.setTitre(dto.titre());
        devoir.setDescription(dto.description());
        devoir.setDateRendu(dto.dateRendu());

        Ressources res = ressourcesRepository.findById(dto.idRessource())
                .orElseThrow(() -> new RuntimeException("Ressource non trouvée"));
        devoir.setRessource(res);

        List<Classe> classes = classeRepository.findAllById(dto.idsClasses());
        if(classes.isEmpty()) throw new RuntimeException("Au moins une classe doit être sélectionnée");

        devoir.getClasses().clear();
        devoir.getClasses().addAll(classes);

        Devoir updated = devoirRepository.save(devoir);
        return convertToDTO(updated);
    }

    // --- CORRECTION DU DELETE ---
    @Transactional
    public void delete(Integer id) {
        if (!devoirRepository.existsById(id)) {
            throw new RuntimeException("Impossible de supprimer : Devoir inexistant");
        }
        // Purge de la table de jointure devoir_classes
        devoirRepository.deleteLiensClasses(id);
        // Suppression du devoir
        devoirRepository.deleteById(id);
    }
}