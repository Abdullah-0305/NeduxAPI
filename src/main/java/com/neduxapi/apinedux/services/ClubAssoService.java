package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.ClubResponseDTO;
import com.neduxapi.apinedux.entities.ClubAsso;
import com.neduxapi.apinedux.repositories.ClubAssoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClubAssoService {

    @Autowired
    private ClubAssoRepository clubAssoRepository;

    public List<ClubResponseDTO> findByEtablissement(Integer idEtab) {
        return clubAssoRepository.findByEtablissement_IdEtablissement(idEtab)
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

        // Si c'est un refus, on enregistre la raison du refus
        if ("REJECTED".equalsIgnoreCase(status)) {
            club.setReasonRejection(reason);
        } else {
            club.setReasonRejection(null); // On nettoie si c'est validé
        }

        return mapToDTO(clubAssoRepository.save(club));
    }

    public ClubAsso save(ClubAsso clubAsso) {
        return clubAssoRepository.save(clubAsso);
    }

    public void deleteById(Integer id) {
        clubAssoRepository.deleteById(id);
    }

    public ClubAsso findById(Integer id) {
        return clubAssoRepository.findById(id).orElse(null);
    }

    public List<ClubResponseDTO> findByEtablissementAndStatus(Integer idEtab, String status) {
        // On passe le statut en majuscules pour éviter les erreurs de saisie (approved -> APPROVED)
        return clubAssoRepository.findByEtablissement_IdEtablissementAndApprovalStatus(idEtab, status.toUpperCase())
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public ClubResponseDTO mapToDTO(ClubAsso club) {
        return new ClubResponseDTO(
                club.getIdClub(),
                club.getNomClub(),
                club.getDescription(),
                club.getSchedule(),
                club.getLocation(),
                club.getResponsable(),
                club.getIconName(),
                club.getGradientStart() != null ? club.getGradientStart() : "#787F8C",
                club.getGradientEnd() != null ? club.getGradientEnd() : "#3F444C",
                club.getApprovalStatus(),
                club.getMotivation(),
                club.getReasonRejection(),
                Boolean.TRUE.equals(club.getEstPublic())
        );
    }
}