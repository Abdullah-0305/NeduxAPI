package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Justificatif;
import com.neduxapi.apinedux.services.JustificatifService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/justificatifs")
@CrossOrigin("*")
public class JustificatifController {

    @Autowired
    private JustificatifService justificatifService;

    @Operation(summary = "Déposer un justificatif pour une absence spécifique")
    @PostMapping(value = "/deposer", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> deposer(
            @RequestParam("file") MultipartFile file,
            @RequestParam("motif") String motif,
            @RequestParam("idAssiduite") Integer idAssiduite) {
        try {
            justificatifService.enregistrerJustificatif(file, motif, idAssiduite);
            return ResponseEntity.ok("Justificatif déposé avec succès, en attente de validation.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }

    @Operation(summary = "Supprimer le justificatif lié à une absence spécifique")
    @DeleteMapping("/absence/{idAssiduite}")
    public ResponseEntity<?> supprimerParAbsence(@PathVariable Integer idAssiduite) {
        try {
            justificatifService.supprimerJustificatifParAssiduite(idAssiduite);
            return ResponseEntity.ok("Justificatif supprimé et absence réinitialisée.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }
}