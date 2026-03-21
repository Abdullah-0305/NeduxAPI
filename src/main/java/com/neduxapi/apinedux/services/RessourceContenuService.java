package com.neduxapi.apinedux.services;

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
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
@RequiredArgsConstructor
public class RessourceContenuService {
    private final DossierRepository dossierRepository;
    private final FichierRepository fichierRepository;
    private final RessourcesRepository ressourceRepository;

    // Un seul dossier par ressource, pas de sous-dossiers physiques
    private final String BASE_PATH = "uploads/ressources/";

    @Transactional
    public DossierRessource creerDossier(String nom, Integer idRessource, Integer idParent) {
        Ressources res = ressourceRepository.findById(idRessource).orElseThrow();

        DossierRessource dossier = new DossierRessource();
        dossier.setNom(nom);
        dossier.setRessource(res);

        if (idParent != null) {
            DossierRessource parent = dossierRepository.findById(idParent).orElseThrow();
            dossier.setParent(parent);
        }

        // On n'a plus besoin de "path" physique complexe
        // Le path devient purement indicatif pour le front si besoin
        dossier.setPath(nom);

        return dossierRepository.save(dossier);
    }

    @Transactional
    public FichierRessource ajouterFichier(MultipartFile file, Integer idDossier, Integer idRessource) throws IOException {
        DossierRessource dossier = dossierRepository.findById(idDossier).orElseThrow();
        Ressources res = ressourceRepository.findById(idRessource).orElseThrow();

        // 1. On crée le dossier de la ressource s'il n'existe pas (un seul niveau)
        Path ressourceRoot = Paths.get(BASE_PATH + idRessource);
        if (!Files.exists(ressourceRoot)) Files.createDirectories(ressourceRoot);

        // 2. Nom unique pour éviter les collisions (plusieurs fichiers "cours.pdf" dans des dossiers virtuels différents)
        String uniqueName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path targetPath = ressourceRoot.resolve(uniqueName);

        // 3. Copie physique unique
        Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

        // 4. Enregistrement en base
        FichierRessource f = new FichierRessource();
        f.setNom(file.getOriginalFilename()); // Nom d'affichage pour le WPF
        f.setUrl(uniqueName);                 // Nom réel sur le disque
        f.setTailleOctets(file.getSize());
        f.setType(getFileExtension(file.getOriginalFilename()));
        f.setDossier(dossier);
        f.setRessource(res);
        f.setPath(targetPath.toString()); // Path vers le fichier plat

        return fichierRepository.save(f);
    }

    private String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf(".");
        return (lastDot == -1) ? "" : fileName.substring(lastDot + 1);
    }
}