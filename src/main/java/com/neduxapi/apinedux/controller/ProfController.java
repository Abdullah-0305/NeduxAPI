package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.entities.Prof;
import com.neduxapi.apinedux.services.EtudiantService;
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
@RequestMapping("/api/prof")
@CrossOrigin("*")
@Tag(name = "Prof", description = "Gestion des professeurs")
@SecurityRequirement(name = "bearerAuth")
public class ProfController {

    @Autowired
    private ProfService profService;

    @Operation(summary = "Récupérer tous les profs")
    @GetMapping
    public List<Prof> getAll() {
        return profService.findAll();
    }

    @Operation(summary = "Récupérer un étudiant par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Prof> getById(@PathVariable Integer id) {
        Prof prof = profService.findById(id);
        return prof != null ? ResponseEntity.ok(prof) : ResponseEntity.notFound().build();
    }

    @Operation(
            summary = "Mettre à jour un prof",
            description = "Met à jour les informations d'un prof existant. L'ID doit être présent dans l'objet envoyé."
    )
    @ApiResponse(responseCode = "200", description = "Prof mis à jour avec succès")
    @ApiResponse(responseCode = "404", description = "Prof non trouvé")
    @PutMapping("/{id}") // On utilise PUT pour la mise à jour
    public ResponseEntity<Prof> update(@PathVariable Integer id, @RequestBody Prof prof) {
        // On vérifie si l'admin existe avant de mettre à jour
        if (profService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        // On s'assure que l'ID de l'objet est celui de l'URL
        prof.setIdUtilisateur(id);

        return ResponseEntity.ok(profService.save(prof));
    }

    @Operation(summary = "Supprimer un prof")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        profService.delete(id);
        return ResponseEntity.ok().build();
    }
}