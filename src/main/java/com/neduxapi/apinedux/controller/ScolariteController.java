package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.*;
import com.neduxapi.apinedux.services.RessourcesService;
import com.neduxapi.apinedux.services.ScolariteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/scolarite")
@RequiredArgsConstructor
@CrossOrigin("*")
@Tag(name = "Scolarité & Notes", description = "Gestion des ressources pédagogiques et des résultats académiques")
@SecurityRequirement(name = "bearerAuth")
public class ScolariteController {

    private final ScolariteService scolariteService;
    private final RessourcesService ressourcesService;

    // --- SECTION RESSOURCES (ADMIN/PROF) ---

    @Operation(summary = "Lister les matières par établissement (Admin Desktop)")
    @GetMapping("/ressources/etablissement/{idEtab}")
    public ResponseEntity<List<RessourceResponseDTO>> getByEtab(@PathVariable Integer idEtab) {
        return ResponseEntity.ok(ressourcesService.listerParEtablissement(idEtab));
    }

    @Operation(summary = "Ajouter un support de cours (Prof Desktop)",
            description = "Envoie le titre, le texte et le fichier via Multipart Form Data.")
    @PostMapping(value = "/ressources/{idRes}/contenu", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> addSupport(
            @PathVariable Integer idRes,
            @RequestParam String titre,
            @RequestParam(required = false) String texte,
            @RequestPart(value = "file", required = false) MultipartFile file) {
        try {
            ressourcesService.ajouterContenu(idRes, titre, texte, file);
            return ResponseEntity.status(HttpStatus.CREATED).body("Support pédagogique ajouté avec succès.");
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de l'enregistrement du fichier.");
        }
    }

    // --- SECTION NOTES (PROF) ---

    @Operation(summary = "Enregistrer la note d'un élève (Prof Desktop)",
            description = "Saisie unitaire. Crée automatiquement le devoir s'il n'existe pas encore.")
    @PostMapping("/notes/saisie")
    public ResponseEntity<Void> saisirNote(@RequestBody SaisieNoteDTO dto) {
        scolariteService.enregistrerNoteIndividuelle(dto);
        return ResponseEntity.ok().build();
    }

    // --- SECTION BULLETIN (MOBILE/PDF) ---

    @Operation(summary = "Récupérer le bulletin d'un étudiant (Mobile)",
            description = "Calcule les moyennes pondérées par matière et fournit le détail des notes pour un semestre.")
    @GetMapping("/bulletin/etudiant/{idEtudiant}")
    public ResponseEntity<List<MoyenneMatiereDTO>> getBulletin(
            @PathVariable Integer idEtudiant,
            @Parameter(description = "Numéro du semestre (1 ou 2)") @RequestParam Integer semestre) {
        return ResponseEntity.ok(scolariteService.genererBulletin(idEtudiant, semestre));
    }
}