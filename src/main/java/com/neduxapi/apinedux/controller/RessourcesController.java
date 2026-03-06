package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.*;
import com.neduxapi.apinedux.entities.Ressources;
import com.neduxapi.apinedux.services.RessourcesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/ressources")
@RequiredArgsConstructor
@CrossOrigin("*")
@Tag(name = "Gestion des Ressources", description = "Endpoints pour la création des matières, l'attribution des professeurs et l'ajout de supports de cours (fichiers).")
public class RessourcesController {

    private final RessourcesService ressourcesService;

    @Operation(summary = "Créer une matière (Admin Desktop)")
    @PostMapping
    public ResponseEntity<Ressources> create(@RequestBody RessourceRequestDTO dto) {
        return ResponseEntity.status(201).body(ressourcesService.creerRessource(dto));
    }

    @Operation(summary = "Ajouter un support de cours (Prof Desktop / Mobile)")
    @PostMapping(value = "/{id}/contenu", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> addContenu(
            @PathVariable Integer id,
            @RequestParam("titre") String titre,
            @RequestParam(value = "texte", required = false) String texte,
            @RequestPart(value = "file", required = false) MultipartFile file) {
        try {
            ressourcesService.ajouterContenu(id, titre, texte, file);
            return ResponseEntity.ok("Contenu ajouté avec succès");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }

    @Operation(summary = "Lister toutes les matières d'un établissement (Admin Desktop)")
    @GetMapping("/etablissement/{idEtab}")
    public ResponseEntity<List<RessourceResponseDTO>> getByEtab(@PathVariable Integer idEtab) {
        return ResponseEntity.ok(ressourcesService.listerParEtablissement(idEtab));
    }

    @Operation(summary = "Supprimer une matière par son nom (Admin Desktop)")
    @DeleteMapping("/nom/{titre}")
    public ResponseEntity<String> deleteByNom(@PathVariable String titre) {
        try {
            ressourcesService.supprimerParNom(titre);
            return ResponseEntity.ok("Ressource '" + titre + "' supprimée avec succès.");
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}