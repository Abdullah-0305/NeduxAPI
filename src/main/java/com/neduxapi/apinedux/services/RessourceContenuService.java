package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.DossierDTO;
import com.neduxapi.apinedux.dto.FichierDTO;
import com.neduxapi.apinedux.entities.DossierRessource;
import com.neduxapi.apinedux.entities.FichierRessource;
import com.neduxapi.apinedux.entities.Ressources;
import com.neduxapi.apinedux.repositories.DossierRepository;
import com.neduxapi.apinedux.repositories.FichierRepository;
import com.neduxapi.apinedux.repositories.RessourcesRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RessourceContenuService {
    private final DossierRepository dossierRepository;
    private final FichierRepository fichierRepository;
    private final RessourcesRepository ressourceRepository;

    private final String BASE_PATH = "uploads/ressources/";

    // --- DOSSIERS ---

    public List<DossierDTO> getDossiersByRessource(Integer idRessource) {
        return dossierRepository.findByRessource_IdRessources(idRessource)
                .stream()
                .map(this::mapToDossierDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public DossierDTO creerDossier(String nom, Integer idRessource, Integer idParent) {
        Ressources res = ressourceRepository.findById(idRessource).orElseThrow();
        DossierRessource dossier = new DossierRessource();
        dossier.setNom(nom);
        dossier.setRessource(res);

        if (idParent != null) {
            DossierRessource parent = dossierRepository.findById(idParent).orElseThrow();
            dossier.setParent(parent);
        }

        return mapToDossierDTO(dossierRepository.save(dossier));
    }

    // --- FICHIERS ---

    public List<FichierDTO> getFichiersByRessource(Integer idRessource) {
        return fichierRepository.findByRessource_IdRessources(idRessource)
                .stream()
                .map(this::mapToFichierDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public FichierDTO ajouterFichier(MultipartFile file, Integer idDossier, Integer idRessource) throws IOException {
        // 1. Récupération de la ressource (obligatoire)
        Ressources res = ressourceRepository.findById(idRessource)
                .orElseThrow(() -> new RuntimeException("Ressource introuvable"));

        // 2. Récupération du dossier (optionnel)
        DossierRessource dossier = null;
        if (idDossier != null && idDossier > 0) {
            dossier = dossierRepository.findById(idDossier)
                    .orElseThrow(() -> new RuntimeException("Dossier introuvable"));
        }

        // 3. Gestion du stockage physique
        Path ressourceRoot = Paths.get(BASE_PATH + idRessource);
        if (!Files.exists(ressourceRoot)) Files.createDirectories(ressourceRoot);

        String uniqueName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path targetPath = ressourceRoot.resolve(uniqueName);
        Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

        // 4. Création de l'entité
        FichierRessource f = new FichierRessource();
        f.setNom(file.getOriginalFilename());
        f.setUrl(uniqueName);
        f.setTailleOctets(file.getSize());
        f.setType(getFileExtension(file.getOriginalFilename()));

        f.setRessource(res);
        f.setDossier(dossier); // Sera null si idDossier n'est pas fourni
        f.setPath(targetPath.toString());

        return mapToFichierDTO(fichierRepository.save(f));
    }

    // --- MAPPERS ---

    public DossierDTO mapToDossierDTO(DossierRessource d) {
        return new DossierDTO(
                d.getIdDossier(),
                d.getNom(),
                d.getParent() != null ? d.getParent().getIdDossier() : null,
                d.getRessource().getIdRessources(),
                null, // Path géré par le client si liste plate
                null, // Pas de listes imbriquées pour éviter la récursion
                null
        );
    }

    public FichierDTO mapToFichierDTO(FichierRessource f) {
        return new FichierDTO(
                f.getIdFichier(),
                f.getNom(),
                f.getUrl(),
                f.getType(),
                f.getDossier() != null ? f.getDossier().getIdDossier() : null,
                f.getRessource().getIdRessources(),
                null,
                f.getTailleOctets()
        );
    }

    private String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf(".");
        return (lastDot == -1) ? "" : fileName.substring(lastDot + 1);
    }

    // --- RENAME ---

    @Transactional
    public DossierDTO renommerDossier(Integer idDossier, String nouveauNom) {
        DossierRessource dossier = dossierRepository.findById(idDossier)
                .orElseThrow(() -> new RuntimeException("Dossier introuvable"));
        dossier.setNom(nouveauNom);
        return mapToDossierDTO(dossierRepository.save(dossier));
    }

    @Transactional
    public FichierDTO renommerFichier(Integer idFichier, String nouveauNom) {
        FichierRessource fichier = fichierRepository.findById(idFichier)
                .orElseThrow(() -> new RuntimeException("Fichier introuvable"));
        fichier.setNom(nouveauNom);
        return mapToFichierDTO(fichierRepository.save(fichier));
    }

    // --- DELETE ---

    @Transactional
    public void supprimerFichier(Integer idFichier) throws IOException {
        FichierRessource fichier = fichierRepository.findById(idFichier)
                .orElseThrow(() -> new RuntimeException("Fichier introuvable"));

        // Suppression physique
        Path path = Paths.get(fichier.getPath());
        Files.deleteIfExists(path);

        // Suppression base
        fichierRepository.delete(fichier);
    }

    @Transactional
    public void supprimerDossier(Integer idDossier) throws IOException {
        DossierRessource dossier = dossierRepository.findById(idDossier)
                .orElseThrow(() -> new RuntimeException("Dossier introuvable"));

        // 1. Supprimer récursivement les fichiers physiques des sous-dossiers
        supprimerContenuPhysiqueRec(dossier);

        // 2. Supprimer de la base (le CascadeType.ALL s'occupe des sous-dossiers et fichiers en DB)
        dossierRepository.delete(dossier);
    }

    private void supprimerContenuPhysiqueRec(DossierRessource dossier) throws IOException {
        // Supprimer les fichiers du dossier actuel
        for (FichierRessource f : dossier.getFichiers()) {
            Files.deleteIfExists(Paths.get(f.getPath()));
        }
        // Aller dans les sous-dossiers
        for (DossierRessource sousD : dossier.getSousDossiers()) {
            supprimerContenuPhysiqueRec(sousD);
        }
    }

    @Transactional
    public void updateDescription(Integer idRessource, String description) {
        Ressources res = ressourceRepository.findById(idRessource)
                .orElseThrow(() -> new RuntimeException("Ressource introuvable"));

        res.setDescription(description);
        ressourceRepository.save(res);
    }
}