package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.DossierDTO;
import com.neduxapi.apinedux.dto.FichierDTO;
import com.neduxapi.apinedux.services.RessourceContenuService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ressources-contenu")
@RequiredArgsConstructor
@CrossOrigin("*")
public class RessourceContenuController {

    private final RessourceContenuService service;

    @GetMapping("/{idRessource}/dossiers")
    public ResponseEntity<List<DossierDTO>> getDossiers(@PathVariable Integer idRessource) {
        return ResponseEntity.ok(service.getDossiersByRessource(idRessource));
    }

    @GetMapping("/{idRessource}/fichiers")
    public ResponseEntity<List<FichierDTO>> getFichiers(@PathVariable Integer idRessource) {
        return ResponseEntity.ok(service.getFichiersByRessource(idRessource));
    }

    @PostMapping("/dossier")
    public ResponseEntity<DossierDTO> createDossier(
            @RequestParam String nom,
            @RequestParam Integer idRessource,
            @RequestParam(required = false) Integer idParent) {
        return ResponseEntity.ok(service.creerDossier(nom, idRessource, idParent));
    }

    @PostMapping(value = "/fichier", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<FichierDTO> uploadFichier(
            @RequestParam MultipartFile file,
            @RequestParam(required = false) Integer idDossier,
            @RequestParam Integer idRessource) throws IOException {
        return ResponseEntity.ok(service.ajouterFichier(file, idDossier, idRessource));
    }

    // --- RENOMMAGE ---

    @PatchMapping("/dossier/{id}/rename")
    public ResponseEntity<DossierDTO> renameDossier(
            @PathVariable Integer id,
            @RequestParam String nouveauNom) { // On récupère depuis l'URL
        return ResponseEntity.ok(service.renommerDossier(id, nouveauNom));
    }

    @PatchMapping("/fichier/{id}/rename")
    public ResponseEntity<FichierDTO> renameFichier(
            @PathVariable Integer id,
            @RequestBody String nouveauNom) {
        String nomNettoye = nouveauNom.replace("\"", "");
        return ResponseEntity.ok(service.renommerFichier(id, nomNettoye));
    }

    // --- SUPPRESSION ---

    @DeleteMapping("/dossier/{id}")
    public ResponseEntity<?> deleteDossier(@PathVariable Integer id) {
        try {
            service.supprimerDossier(id);
            return ResponseEntity.ok().build();
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Erreur lors de la suppression physique : " + e.getMessage());
        }
    }

    @DeleteMapping("/fichier/{id}")
    public ResponseEntity<?> deleteFichier(@PathVariable Integer id) {
        try {
            service.supprimerFichier(id);
            return ResponseEntity.ok().build();
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Erreur lors de la suppression du fichier : " + e.getMessage());
        }
    }

    @Operation(summary = "Mettre à jour la description d'une ressource")
    @PatchMapping("/ressource/{idRessource}/description")
    public ResponseEntity<?> updateDescription(
            @PathVariable Integer idRessource,
            @RequestBody Map<String, String> payload) {
        try {
            String nouvelleDescription = payload.get("description");
            service.updateDescription(idRessource, nouvelleDescription);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }
}