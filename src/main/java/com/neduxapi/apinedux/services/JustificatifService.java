package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Assiduite;
import com.neduxapi.apinedux.entities.Justificatif;
import com.neduxapi.apinedux.repositories.AssiduiteRepository;
import com.neduxapi.apinedux.repositories.JustificatifRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class JustificatifService {

    @Autowired private JustificatifRepository justificatifRepository;
    @Autowired private AssiduiteRepository assiduiteRepository;

    private final String uploadPath = "justificatifs/";

    @Transactional
    public void enregistrerJustificatif(MultipartFile file, String motif, Integer idAssiduite) throws IOException {
        // 1. Récupérer l'absence
        Assiduite absence = assiduiteRepository.findById(idAssiduite)
                .orElseThrow(() -> new RuntimeException("Absence non trouvée"));

        // 2. Sauvegarde du fichier
        String extension = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
        String fileName = "JUSTIF_" + idAssiduite + "_" + System.currentTimeMillis() + extension;

        Path root = Paths.get(uploadPath);
        if (!Files.exists(root)) Files.createDirectories(root);
        Files.copy(file.getInputStream(), root.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);

        // 3. Création du Justificatif
        Justificatif j = new Justificatif();
        j.setDescription(motif); // Le motif écrit par l'élève
        j.setUrlDocument(fileName);
        j.setStatut("EN_ATTENTE");
        j.setDateDepot(LocalDate.from(LocalDateTime.now()));

        Justificatif savedJ = justificatifRepository.save(j);

        // 4. Mise à jour de l'Assiduité
        absence.setJustificatif(savedJ);
        absence.setStatut("En attente");
        // On met à jour le motif global de l'absence avec celui du justificatif
        absence.setMotif(motif);

        assiduiteRepository.save(absence);
    }

    @Transactional
    public void supprimerJustificatifParAssiduite(Integer idAssiduite) throws IOException {
        // 1. Récupérer l'absence
        Assiduite absence = assiduiteRepository.findById(idAssiduite)
                .orElseThrow(() -> new RuntimeException("Absence introuvable"));

        // 2. Vérifier s'il y a un justificatif
        Justificatif j = absence.getJustificatif();
        if (j == null) {
            throw new RuntimeException("Aucun justificatif n'est associé à cette absence.");
        }

        // 3. Supprimer le fichier physique sur le serveur
        Path path = Paths.get(uploadPath + j.getUrlDocument());
        Files.deleteIfExists(path);

        // 4. Détacher le justificatif de l'absence AVANT la suppression
        absence.setJustificatif(null);
        absence.setStatut("Non justifiée");
        absence.setMotif(null);
        assiduiteRepository.save(absence);

        // 5. Supprimer définitivement l'entrée Justificatif en base
        justificatifRepository.delete(j);
    }
}
