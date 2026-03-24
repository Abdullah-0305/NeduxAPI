package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.controller.Announcement;
import com.neduxapi.apinedux.dto.AnnouncementDTO;
import com.neduxapi.apinedux.entities.ClubAsso;
import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.repositories.AnnouncementRepository;
import com.neduxapi.apinedux.repositories.ClubAssoRepository;
import com.neduxapi.apinedux.repositories.EtudiantRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnnouncementService {
    @Autowired private AnnouncementRepository announcementRepository;
    @Autowired private ClubAssoRepository clubRepository;
    @Autowired private EtudiantRepository etudiantRepository;

    // Chemin de base pour les uploads (tu peux le mettre dans application.properties)
    private final String uploadRoot = "uploads/clubs/";

    @Transactional
    public AnnouncementDTO createAnnouncement(Integer idClub, Integer idUser, String content, MultipartFile file) {
        ClubAsso club = clubRepository.findById(idClub)
                .orElseThrow(() -> new RuntimeException("Club introuvable"));
        Etudiant auteur = etudiantRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        Announcement ann = new Announcement();
        ann.setContent(content);
        ann.setClub(club);
        ann.setAuteur(auteur);

        if (file != null && !file.isEmpty()) {
            try {
                // 1. Créer le chemin spécifique : uploads/clubs/{idClub}/
                Path clubPath = Paths.get(uploadRoot + idClub).toAbsolutePath().normalize();
                Files.createDirectories(clubPath); // Crée les dossiers s'ils n'existent pas

                // 2. Nettoyer le nom du fichier et ajouter un timestamp pour l'unicité
                String originalFileName = StringUtils.cleanPath(file.getOriginalFilename());
                String fileName = System.currentTimeMillis() + "_" + originalFileName;

                // 3. Sauvegarder physiquement le fichier
                Path targetLocation = clubPath.resolve(fileName);
                Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

                // 4. Enregistrer le chemin relatif en BDD pour le front
                ann.setFilePath("/" + uploadRoot + idClub + "/" + fileName);
                ann.setFileName(originalFileName);

            } catch (IOException ex) {
                throw new RuntimeException("Erreur lors du stockage du fichier", ex);
            }
        }

        Announcement saved = announcementRepository.save(ann);
        return mapToDTO(saved);
    }

    public List<AnnouncementDTO> findByClub(Integer idClub) {
        return announcementRepository.findByClub_IdClubOrderByDatePublicationDesc(idClub)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteAnnouncement(Integer idAnnouncement) {
        Announcement ann = announcementRepository.findById(idAnnouncement)
                .orElseThrow(() -> new RuntimeException("Annonce introuvable"));

        // 1. Supprimer le fichier physique s'il existe
        if (ann.getFilePath() != null) {
            try {
                // On transforme le chemin relatif (/uploads/...) en chemin absolu sur le disque
                // On enlève le "/" au début pour que Paths.get fonctionne correctement
                Path path = Paths.get(ann.getFilePath().substring(1));
                Files.deleteIfExists(path);
            } catch (IOException e) {
                // On log l'erreur mais on ne bloque pas la suppression en BDD
                System.err.println("Impossible de supprimer le fichier : " + e.getMessage());
            }
        }

        // 2. Supprimer l'entrée en base de données
        announcementRepository.delete(ann);
    }

    public AnnouncementDTO mapToDTO(Announcement a) {
        return new AnnouncementDTO(
                a.getIdAnnouncement(),
                a.getContent(),
                a.getFilePath(),
                a.getFileName(),
                a.getDatePublication().toString(),
                a.getAuteur() != null ? a.getAuteur().getPrenom() + " " + a.getAuteur().getNom() : "Anonyme"
        );
    }
}
