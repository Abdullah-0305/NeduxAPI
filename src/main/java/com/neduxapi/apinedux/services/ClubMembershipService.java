package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.MemberDTO;
import com.neduxapi.apinedux.entities.ClubAsso;
import com.neduxapi.apinedux.entities.Compose;
import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.repositories.ClubAssoRepository;
import com.neduxapi.apinedux.repositories.ComposeRepository;
import com.neduxapi.apinedux.repositories.EtudiantRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClubMembershipService {

    private final ComposeRepository composeRepository;
    private final ClubAssoRepository clubRepository;
    private final EtudiantRepository etudiantRepository;

    @Transactional
    public String joinClub(Integer idClub, Integer idEtudiant) {
        ClubAsso club = clubRepository.findById(idClub).orElseThrow();
        Etudiant etu = etudiantRepository.findById(idEtudiant).orElseThrow();

        // Vérifier si déjà membre ou en attente
        if (composeRepository.findByClub_IdClubAndEtudiant_IdUtilisateur(idClub, idEtudiant).isPresent()) {
            return "Déjà membre ou demande en cours.";
        }

        Compose adhesion = new Compose();
        adhesion.setClub(club);
        adhesion.setEtudiant(etu);
        adhesion.setRole("Membre");
        adhesion.setDateAdhesion(LocalDate.now());

        // Logique Public/Privé
        if (Boolean.TRUE.equals(club.getEstPublic())) {
            adhesion.setStatut("VALIDE");
            composeRepository.save(adhesion);
            return "Bienvenue dans le club !";
        } else {
            adhesion.setStatut("EN_ATTENTE");
            composeRepository.save(adhesion);
            return "Demande envoyée au responsable du club.";
        }
    }

    @Transactional
    public void updateJoinRequest(Integer idClub, Integer idEtudiant, String status) {
        Compose c = composeRepository.findByClub_IdClubAndEtudiant_IdUtilisateur(idClub, idEtudiant)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        if ("ACCEPTED".equalsIgnoreCase(status)) {
            c.setStatut("VALIDE");
            composeRepository.save(c);
        } else {
            composeRepository.delete(c); // On supprime si refusé pour permettre de re-demander plus tard
        }
    }

    @Transactional
    public void updateRole(Integer idClub, Integer idEtudiant, String newRole) {
        Compose c = composeRepository.findByClub_IdClubAndEtudiant_IdUtilisateur(idClub, idEtudiant)
                .orElseThrow();
        c.setRole(newRole);
        composeRepository.save(c);
    }

    @Transactional
    public void leaveOrExclude(Integer idClub, Integer idEtudiant) {
        Compose c = composeRepository.findByClub_IdClubAndEtudiant_IdUtilisateur(idClub, idEtudiant)
                .orElseThrow();
        composeRepository.delete(c);
    }

    public List<String> getUniqueRoles(Integer idClub) {
        return composeRepository.findByClub_IdClub(idClub).stream()
                .map(Compose::getRole)
                .distinct() // Évite les doublons
                .collect(Collectors.toList());
    }

    public List<MemberDTO> getPendingRequests(Integer idClub) {
        return composeRepository.findByClub_IdClubAndStatut(idClub, "EN_ATTENTE")
                .stream()
                .map(this::mapToMemberDTO)
                .collect(Collectors.toList());
    }

    // Optionnel : Une méthode pour avoir TOUS les membres validés
    public List<MemberDTO> getValidatedMembers(Integer idClub) {
        return composeRepository.findByClub_IdClubAndStatut(idClub, "VALIDE")
                .stream()
                .map(this::mapToMemberDTO)
                .collect(Collectors.toList());
    }

    public MemberDTO mapToMemberDTO(Compose c) {
        return new MemberDTO(
                c.getId(),
                c.getEtudiant().getIdUtilisateur(),
                c.getEtudiant().getNom(),
                c.getEtudiant().getPrenom(),
                c.getEtudiant().getMail(),
                c.getRole(),
                c.getDateAdhesion().toString(),
                c.getStatut()
        );
    }


}
