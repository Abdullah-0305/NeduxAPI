package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Prof;
import com.neduxapi.apinedux.services.ProfService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profs") // Passage au pluriel pour le standard REST
@CrossOrigin("*")
@Tag(name = "Prof", description = "Gestion des professeurs et de leurs spécialités")
@SecurityRequirement(name = "bearerAuth")
public class ProfController {

    @Autowired
    private ProfService profService;

    @Operation(summary = "Récupérer tous les professeurs")
    @GetMapping
    public List<Prof> getAll() {
        return profService.findAll();
    }

    @Operation(summary = "Récupérer un professeur par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Prof> getById(@PathVariable Integer id) {
        Prof prof = profService.findById(id);
        return prof != null ? ResponseEntity.ok(prof) : ResponseEntity.notFound().build();
    }

    // --- NOUVEAUX ENDPOINTS UTILES ---

    @Operation(summary = "Rechercher par spécialité", description = "Permet de lister tous les profs d'un domaine (ex: Informatique, Mathématiques)")
    @GetMapping("/specialite/{specialite}")
    public List<Prof> getBySpecialite(@PathVariable String specialite) {
        return profService.findBySpecialite(specialite);
    }

    // ---------------------------------

    @Operation(
            summary = "Mettre à jour un prof",
            description = "Met à jour les informations d'un prof existant (nom, spécialité, etc.)."
    )
    @ApiResponse(responseCode = "200", description = "Prof mis à jour avec succès")
    @ApiResponse(responseCode = "404", description = "Prof non trouvé")
    @PutMapping("/{id}")
    public ResponseEntity<Prof> update(@PathVariable Integer id, @RequestBody Prof prof) {
        if (profService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        prof.setIdUtilisateur(id);
        return ResponseEntity.ok(profService.save(prof));
    }

    @Operation(summary = "Supprimer un prof")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (profService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        profService.delete(id);
        return ResponseEntity.noContent().build();
    }
}