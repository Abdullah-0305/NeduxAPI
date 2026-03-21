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

    private final String BASE_PATH = "uploads/ressources/";

    @Transactional
    public DossierRessource creerDossier(String nom, Integer idRessource, Integer idParent) {
        Ressources res = ressourceRepository.findById(idRessource).orElseThrow();
        DossierRessource dossier = new DossierRessource();
        dossier.setNom(nom);
        dossier.setRessource(res);

        String fullPath = BASE_PATH + idRessource + "/";

        if (idParent != null) {
            DossierRessource parent = dossierRepository.findById(idParent).orElseThrow();
            dossier.setParent(parent);
            fullPath = parent.getPath() + nom + "/";
        } else {
            fullPath += nom + "/";
        }

        dossier.setPath(fullPath);

        // Création physique du dossier
        try {
            Files.createDirectories(Paths.get(fullPath));
        } catch (IOException e) {
            throw new RuntimeException("Erreur création dossier physique");
        }

        return dossierRepository.save(dossier);
    }

    @Transactional
    public FichierRessource ajouterFichier(MultipartFile file, Integer idDossier, Integer idRessource) throws IOException {
        DossierRessource dossier = dossierRepository.findById(idDossier).orElseThrow();
        Ressources res = ressourceRepository.findById(idRessource).orElseThrow();

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path targetPath = Paths.get(dossier.getPath()).resolve(fileName);

        Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

        FichierRessource f = new FichierRessource();
        f.setNom(file.getOriginalFilename());
        f.setUrl(fileName);
        f.setTailleOctets(file.getSize());
        f.setType(getFileExtension(file.getOriginalFilename()));
        f.setDossier(dossier);
        f.setRessource(res);
        f.setPath(targetPath.toString());

        return fichierRepository.save(f);
    }

    private String getFileExtension(String fileName) {
        return fileName.substring(fileName.lastIndexOf(".") + 1);
    }
}
