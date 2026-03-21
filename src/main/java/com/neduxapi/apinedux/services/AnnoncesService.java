package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.AnnonceDTO;
import com.neduxapi.apinedux.entities.AnnonceVue;
import com.neduxapi.apinedux.entities.Annonces;
import com.neduxapi.apinedux.entities.Utilisateur;
import com.neduxapi.apinedux.repositories.AnnonceVueRepository;
import com.neduxapi.apinedux.repositories.AnnoncesRepository;
import com.neduxapi.apinedux.repositories.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnnoncesService {

    private final AnnoncesRepository annoncesRepository;
    private final AnnonceVueRepository annonceVueRepository;
    private final UtilisateurRepository utilisateurRepository;

    /**
     * Récupère les annonces pour un utilisateur et marque le statut IsRead
     */
    public List<AnnonceDTO> getAnnoncesForUser(Integer idUser) {
        Utilisateur user = utilisateurRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        Integer idEtab = user.getEtablissement().getIdEtablissement();
        String role = user.getRole(); // Récupère "ADMIN", "PROFESSEUR" ou "ELEVE"

        List<Annonces> annonces;

        if ("ADMIN".equals(role)) {
            // L'admin voit tout
            annonces = annoncesRepository.findByEtablissement_IdEtablissementOrderByDatePublicationDesc(idEtab);
        } else {
            // Préparation des cibles selon le rôle
            List<String> ciblesPossibles = new java.util.ArrayList<>();
            ciblesPossibles.add("Tout le monde");

            if ("PROFESSEUR".equals(role)) {
                ciblesPossibles.add("Professeurs");
            } else if ("ELEVE".equals(role)) {
                ciblesPossibles.add("Élèves");
            }

            // Requête avec la liste des cibles (ex: ["TOUT_LE_MONDE", "Professeurs"])
            annonces = annoncesRepository.findByEtablissement_IdEtablissementAndCibleInOrderByDatePublicationDesc(
                    idEtab,
                    ciblesPossibles
            );
        }

        // Mapping DTO (le reste de ton code ne change pas)
        return annonces.stream().map(a -> {
            AnnonceDTO dto = new AnnonceDTO();
            dto.setId(a.getIdAnnonce());
            dto.setTitle(a.getTitre());
            dto.setContent(a.getContenu());
            dto.setDate(a.getDatePublication());
            dto.setTargetAudience(a.getCible());
            dto.setSender(a.getExpediteur().getNom() + " " + a.getExpediteur().getPrenom());
            dto.setRead(annonceVueRepository.existsByAnnonceAndUtilisateur(a, user));
            return dto;
        }).collect(Collectors.toList());
    }

    /**
     * Marque une annonce comme lue pour un utilisateur
     */
    @Transactional
    public void markAsRead(Integer idAnnonce, Integer idUser) {
        Annonces annonce = annoncesRepository.findById(idAnnonce).orElseThrow();
        Utilisateur user = utilisateurRepository.findById(idUser).orElseThrow();

        // On vérifie si elle n'est pas déjà marquée comme lue pour éviter les doublons
        if (!annonceVueRepository.existsByAnnonceAndUtilisateur(annonce, user)) {
            AnnonceVue vue = new AnnonceVue();
            vue.setAnnonce(annonce);
            vue.setUtilisateur(user);
            vue.setDateLecture(LocalDateTime.now());
            annonceVueRepository.save(vue);
        }
    }

    /**
     * Marque une annonce comme non lue pour un utilisateur
     */
    @Transactional
    public void unmarkAsRead(Integer idAnnonce, Integer idUser) {
        Annonces annonce = annoncesRepository.findById(idAnnonce)
                .orElseThrow(() -> new RuntimeException("Annonce non trouvée"));
        Utilisateur user = utilisateurRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // Si l'entrée existe, on la supprime pour que l'annonce redevienne "Non lue"
        if (annonceVueRepository.existsByAnnonceAndUtilisateur(annonce, user)) {
            annonceVueRepository.deleteByAnnonceAndUtilisateur(annonce, user);
        }
    }

    /**
     * Création d'une nouvelle annonce (Admin ou Prof)
     */
    @Transactional
    public Annonces createAnnonce(AnnonceDTO dto, Integer idExpediteur) {
        Utilisateur exp = utilisateurRepository.findById(idExpediteur).orElseThrow();
        System.out.println("LAAAAAAAAAAAAAAAAAA: " + exp.getPrenom());
        Annonces a = new Annonces();
        a.setTitre(dto.getTitle());
        a.setContenu(dto.getContent());
        a.setCible(dto.getTargetAudience());
        a.setExpediteur(exp);
        a.setEtablissement(exp.getEtablissement());
        a.setDatePublication(LocalDateTime.now());

        return annoncesRepository.save(a);
    }
}