package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.ClubProposalDTO;
import com.neduxapi.apinedux.dto.ClubResponseDTO;
import com.neduxapi.apinedux.dto.MemberDTO;
import com.neduxapi.apinedux.entities.ClubAsso;
import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.repositories.ClubAssoRepository;
import com.neduxapi.apinedux.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClubAssoService {

    @Autowired
    private ClubAssoRepository clubAssoRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;

    public List<ClubResponseDTO> findByEtablissement(Integer idEtab) {
        return clubAssoRepository.findByEtablissement_IdEtablissement(idEtab)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<ClubResponseDTO> findByEtablissementAndStatus(Integer idEtab, String status) {
        return clubAssoRepository.findByEtablissement_IdEtablissementAndApprovalStatus(idEtab, status.toUpperCase())
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public ClubResponseDTO changeVisibility(Integer id, boolean status) {
        ClubAsso club = clubAssoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Club introuvable"));
        club.setEstPublic(status);
        return mapToDTO(clubAssoRepository.save(club));
    }

    @Transactional
    public ClubResponseDTO updateApproval(Integer id, String status, String reason) {
        ClubAsso club = clubAssoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Club introuvable"));
        club.setApprovalStatus(status);
        if ("REJECTED".equalsIgnoreCase(status)) {
            club.setReasonRejection(reason);
        } else {
            club.setReasonRejection(null);
        }
        return mapToDTO(clubAssoRepository.save(club));
    }

    // Sauvegarde avec liaison de l'étudiant responsable
    @Transactional
    public ClubResponseDTO saveWithResponsable(ClubAsso club, Integer idResponsable) {
        Etudiant etu = etudiantRepository.findById(idResponsable)
                .orElseThrow(() -> new RuntimeException("Étudiant responsable introuvable"));
        club.setResponsable(etu);
        return mapToDTO(clubAssoRepository.save(club));
    }

    public ClubAsso findById(Integer id) {
        return clubAssoRepository.findById(id).orElse(null);
    }

    public void deleteById(Integer id) {
        clubAssoRepository.deleteById(id);
    }

    // Version principale utilisée pour le mapping interne
    public ClubResponseDTO mapToDTO(ClubAsso club) {
        return mapToDTO(club, null); // Appelle la version avec idLogue à null par défaut
    }

    // Version avec idLogue pour les filtres et le dashboard
    public ClubResponseDTO mapToDTO(ClubAsso club, Integer idLogue) {
        String nomResponsable = "Inconnu";
        if (club.getResponsable() != null) {
            nomResponsable = club.getResponsable().getPrenom() + " " + club.getResponsable().getNom();
        }

        // --- MAPPING DES MEMBRES ---
        List<MemberDTO> membresDTO = new ArrayList<>();
        if (club.getMembres() != null) {
            membresDTO = club.getMembres().stream()
                    .filter(m ->
                            "VALIDE".equals(m.getStatut()) ||
                                    (idLogue != null && m.getEtudiant().getIdUtilisateur().equals(idLogue))
                    )
                    .map(m -> new MemberDTO(
                            m.getId(),
                            m.getEtudiant().getIdUtilisateur(),
                            m.getEtudiant().getNom(),
                            m.getEtudiant().getPrenom(),
                            m.getEtudiant().getMail(),
                            m.getRole(),
                            m.getDateAdhesion() != null ? m.getDateAdhesion().toString() : "",
                            m.getStatut()
                    )).collect(Collectors.toList());
        }

        return new ClubResponseDTO(
                club.getIdClub(),
                club.getNomClub(),
                club.getDescription(),
                club.getSchedule(),
                club.getLocation(),
                nomResponsable,
                club.getIconName(),
                club.getGradientStart() != null ? club.getGradientStart() : "#787F8C",
                club.getGradientEnd() != null ? club.getGradientEnd() : "#3F444C",
                club.getApprovalStatus(),
                club.getMotivation(),
                club.getReasonRejection(),
                Boolean.TRUE.equals(club.getEstPublic()),
                membresDTO
        );
    }

    // --- RÉCUPÉRATION POUR L'ÉTUDIANT ---

    public List<ClubProposalDTO> getMyProposals(Integer idEtudiant) {
        // On cherche les clubs où cet étudiant est le responsable (créateur)
        return clubAssoRepository.findByResponsable_IdUtilisateur(idEtudiant)
                .stream()
                .map(c -> new ClubProposalDTO(
                        c.getIdClub(),
                        c.getNomClub(),
                        c.getIconName(),
                        c.getApprovalStatus(),
                        c.getReasonRejection(),
                        "Récent" // Tu peux ajouter un champ date dans l'entité si besoin
                )).collect(Collectors.toList());
    }

    public List<ClubResponseDTO> getClubsByFilter(Integer idEtudiant, Integer idEtab, String filter) {
        List<ClubAsso> allApproved = clubAssoRepository.findByEtablissement_IdEtablissementAndApprovalStatus(idEtab, "APPROVED");

        if ("my-clubs".equalsIgnoreCase(filter)) {
            return allApproved.stream()
                    .filter(c -> (c.getResponsable() != null && c.getResponsable().getIdUtilisateur().equals(idEtudiant)) ||
                            c.getMembres().stream().anyMatch(m ->
                                    m.getEtudiant().getIdUtilisateur().equals(idEtudiant) && "VALIDE".equals(m.getStatut())))
                    .map(c -> this.mapToDTO(c, idEtudiant)) // Utilise l'idLogue
                    .collect(Collectors.toList());
        }

        if ("discover".equalsIgnoreCase(filter)) {
            return allApproved.stream()
                    .filter(c -> (c.getResponsable() == null || !c.getResponsable().getIdUtilisateur().equals(idEtudiant)) &&
                            c.getMembres().stream().noneMatch(m ->
                                    m.getEtudiant().getIdUtilisateur().equals(idEtudiant) && "VALIDE".equals(m.getStatut())))
                    .map(c -> this.mapToDTO(c, idEtudiant)) // Utilise l'idLogue
                    .collect(Collectors.toList());
        }

        return allApproved.stream().map(c -> this.mapToDTO(c, idEtudiant)).collect(Collectors.toList());
    }

    @Transactional
    public ClubResponseDTO updateClubDetails(Integer idClub, Integer idResponsable, ClubAsso details) {
        ClubAsso club = clubAssoRepository.findById(idClub)
                .orElseThrow(() -> new RuntimeException("Club introuvable"));

        // Sécurité : Vérifier que c'est bien le responsable qui fait la modif
        if (!club.getResponsable().getIdUtilisateur().equals(idResponsable)) {
            throw new RuntimeException("Action non autorisée : Vous n'êtes pas le responsable de ce club.");
        }

        // Mise à jour des champs autorisés
        if (details.getDescription() != null) club.setDescription(details.getDescription());
        if (details.getSchedule() != null) club.setSchedule(details.getSchedule());
        if (details.getLocation() != null) club.setLocation(details.getLocation());

        // Optionnel : permettre aussi de changer l'icône ou les couleurs ?
        if (details.getIconName() != null) club.setIconName(details.getIconName());

        return mapToDTO(clubAssoRepository.save(club));
    }
}