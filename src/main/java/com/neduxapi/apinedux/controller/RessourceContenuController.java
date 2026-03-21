package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.DossierRessource;
import com.neduxapi.apinedux.entities.FichierRessource;
import com.neduxapi.apinedux.services.RessourceContenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/ressources-contenu")
@RequiredArgsConstructor
public class RessourceContenuController {

    private final RessourceContenuService service;

    @PostMapping("/dossier")
    public ResponseEntity<DossierRessource> createDossier(
            @RequestParam String nom,
            @RequestParam Integer idRessource,
            @RequestParam(required = false) Integer idParent) {
        return ResponseEntity.ok(service.creerDossier(nom, idRessource, idParent));
    }

    @PostMapping(value = "/fichier", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<FichierRessource> uploadFichier(
            @RequestParam MultipartFile file,
            @RequestParam Integer idDossier,
            @RequestParam Integer idRessource) throws IOException {
        return ResponseEntity.ok(service.ajouterFichier(file, idDossier, idRessource));
    }
}
