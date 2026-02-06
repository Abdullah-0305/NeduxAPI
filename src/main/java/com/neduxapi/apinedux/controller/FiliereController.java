package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Filiere;
import com.neduxapi.apinedux.services.FiliereService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/filieres")
@CrossOrigin("*")
@Tag(name = "Filière", description = "Gestion des filières d'études")
@SecurityRequirement(name = "bearerAuth")
public class FiliereController {

    @Autowired
    private FiliereService filiereService;

    @Operation(summary = "Récupérer toutes les filières")
    @GetMapping
    public List<Filiere> getAll() {
        return filiereService.findAll();
    }

    @Operation(summary = "Récupérer une filière par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Filiere> getById(@PathVariable Integer id) {
        Filiere filiere = filiereService.findById(id);
        return filiere != null ? ResponseEntity.ok(filiere) : ResponseEntity.notFound().build();
    }

    // --- ENDPOINT MÉTIER ---

    @Operation(summary = "Lister les filières par établissement", description = "Retourne toutes les filières rattachées à un ID établissement donné.")
    @GetMapping("/etablissement/{idEtab}")
    public List<Filiere> getByEtablissement(@PathVariable Integer idEtab) {
        // À ajouter dans ton service : appelle repository.findByEtablissement_IdEtablissement(idEtab)
        return filiereService.findByEtablissement(idEtab);
    }

    // -----------------------

    @Operation(summary = "Créer une nouvelle filière")
    @ApiResponse(responseCode = "201", description = "Filière créée avec succès")
    @PostMapping
    public ResponseEntity<Filiere> create(@RequestBody Filiere filiere) {
        return ResponseEntity.status(201).body(filiereService.save(filiere));
    }

    @Operation(summary = "Mettre à jour une filière existante")
    @PutMapping("/{id}")
    public ResponseEntity<Filiere> update(@PathVariable Integer id, @RequestBody Filiere filiere) {
        if (filiereService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        filiere.setIdFiliere(id); // Assure-toi que le champ s'appelle idFiliere
        return ResponseEntity.ok(filiereService.save(filiere));
    }

    @Operation(summary = "Supprimer une filière")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (filiereService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        filiereService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}