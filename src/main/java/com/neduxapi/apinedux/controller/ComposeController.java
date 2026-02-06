package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Compose;
import com.neduxapi.apinedux.services.ComposeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compositions") // Pluriel pour le standard REST
@CrossOrigin("*")
@Tag(name = "Adhésion Clubs (Compose)", description = "Gestion des membres des associations et clubs")
@SecurityRequirement(name = "bearerAuth")
public class ComposeController {

    @Autowired
    private ComposeService composeService;

    @Operation(summary = "Lister toutes les adhésions")
    @GetMapping
    public List<Compose> getAll() {
        return composeService.findAll();
    }

    // --- ENDPOINTS MÉTIER CRUCIAUX ---

    @Operation(summary = "Lister les membres d'un club", description = "Retourne tous les étudiants inscrits à un club spécifique.")
    @GetMapping("/club/{idClub}")
    public List<Compose> getByClub(@PathVariable Integer idClub) {
        // À ajouter dans ton service : appelle repository.findByClub_IdClub(idClub)
        return composeService.findByClub(idClub);
    }

    @Operation(summary = "Lister les clubs d'un étudiant", description = "Permet de voir à quelles associations un élève participe.")
    @GetMapping("/etudiant/{idEtudiant}")
    public List<Compose> getByEtudiant(@PathVariable Integer idEtudiant) {
        // À ajouter dans ton service : appelle repository.findByEtudiant_IdUtilisateur(idEtudiant)
        return composeService.findByEtudiant(idEtudiant);
    }

    // ---------------------------------

    @Operation(summary = "Inscrire un étudiant à un club (Adhésion)")
    @ApiResponse(responseCode = "201", description = "Adhésion enregistrée")
    @PostMapping
    public ResponseEntity<Compose> create(@RequestBody Compose compose) {
        return ResponseEntity.status(201).body(composeService.save(compose));
    }

    @Operation(summary = "Modifier une adhésion (ex: changer le rôle/fonction dans le club)")
    @PutMapping("/{id}")
    public ResponseEntity<Compose> update(@PathVariable Integer id, @RequestBody Compose compose) {
        if (composeService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        compose.setId(id); // Assure-toi que le champ ID dans Compose s'appelle 'id'
        return ResponseEntity.ok(composeService.save(compose));
    }

    @Operation(summary = "Désinscrire un étudiant d'un club (Supprimer l'adhésion)")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (composeService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        composeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}