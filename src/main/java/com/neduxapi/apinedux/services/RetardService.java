package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.RetardRequestDTO;
import com.neduxapi.apinedux.dto.RetardResponseDTO;
import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.entities.Retard;
import com.neduxapi.apinedux.repositories.EtudiantRepository;
import com.neduxapi.apinedux.repositories.RetardRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RetardService {
    private final RetardRepository retardRepository;
    private final EtudiantRepository etudiantRepository;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @Transactional
    public RetardResponseDTO updateStatut(Integer id, String nouveauStatut) {
        Retard r = retardRepository.findById(id).orElseThrow();
        r.setStatut(nouveauStatut.replace("\"", ""));
        return mapToDTO(retardRepository.save(r));
    }

    public List<RetardResponseDTO> listerParEtudiant(Integer idEtudiant) {
        return retardRepository.findByEtudiant_IdUtilisateurOrderByDateHeurePrevueDesc(idEtudiant)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public RetardResponseDTO mapToDTO(Retard r) {
        long minutes = java.time.Duration.between(r.getDateHeurePrevue(), r.getDateHeureArrivee()).toMinutes();

        return new RetardResponseDTO(
                r.getIdRetard(),
                r.getEtudiant().getNom() + " " + r.getEtudiant().getPrenom(),
                r.getEtudiant().getClasse().getNomClasse(),
                r.getDateHeurePrevue().format(formatter),
                r.getDateHeureArrivee().format(formatter),
                (int) minutes,
                r.getStatut(),
                r.getMotif(),
                r.getJustificatif() != null ? r.getJustificatif().getUrlDocument() : null
        );
    }

    @Transactional
    public RetardResponseDTO saveFromDTO(RetardRequestDTO dto) {
        String statut = dto.statut();
        List<String> statutsAutorises = List.of("Non justifiée", "Justifiée", "En attente");

        if (!statutsAutorises.contains(statut)) {
            throw new IllegalArgumentException("Statut invalide. Les valeurs autorisées sont : " + statutsAutorises);
        }

        Retard r = new Retard();

        Etudiant etu = etudiantRepository.findById(dto.idEtudiant())
                .orElseThrow(() -> new RuntimeException("Étudiant introuvable"));


        r.setEtudiant(etu);
        r.setDateHeurePrevue(LocalDateTime.parse(dto.dateHeurePrevue(), formatter));
        r.setDateHeureArrivee(LocalDateTime.parse(dto.dateHeureArrivee(), formatter));
        r.setStatut(dto.statut());
        r.setMotif(dto.motif());

        Retard saved = retardRepository.save(r);
        return mapToDTO(saved);
    }

    // Filtres pour l'admin
    public List<RetardResponseDTO> listerRetardsEtab(Integer idEtab) {
        return retardRepository.findByEtudiant_Classe_Etablissement_IdEtablissement(idEtab)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<RetardResponseDTO> listerRetardsParClasse(Integer idClasse, Integer idEtab) {
        return retardRepository.findByEtudiant_Classe_IdClasseAndEtudiant_Classe_Etablissement_IdEtablissement(idClasse, idEtab)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }
}