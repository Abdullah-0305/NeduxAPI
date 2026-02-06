package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Salle;
import com.neduxapi.apinedux.services.SalleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salles") // Pluriel standard
@CrossOrigin("*")
@Tag(name = "Salles", description = "Gestion des locaux et infrastructures")
@SecurityRequirement(name = "bearerAuth")
public class SalleController {

    @Autowired
    private SalleService salleService;

    @Operation(summary = "Récupérer toutes les salles")
    @GetMapping
    public List<Salle> getAll() {
        return salleService.findAll();
    }

    @Operation(summary = "Récupérer une salle par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Salle> getById(@PathVariable Integer id) {
        Salle salle = salleService.findById(id);
        return salle != null ? ResponseEntity.ok(salle) : ResponseEntity.notFound().build();
    }

    // --- ENDPOINTS MÉTIER ---

    @Operation(summary = "Rechercher par capacité minimum", description = "Trouver des salles pouvant accueillir au moins X personnes.")
    @GetMapping("/capacite/{min}")
    public List<Salle> getByCapacite(@PathVariable Integer min) {
        // À ajouter dans ton repository : findByCapaciteGreaterThanEqual
        return salleService.findByCapaciteMin(min);
    }

    // -----------------------

    @Operation(summary = "Créer une nouvelle salle")
    @ApiResponse(responseCode = "201", description = "Salle créée avec succès")
    @PostMapping
    public ResponseEntity<Salle> create(@RequestBody Salle salle) {
        return ResponseEntity.status(201).body(salleService.save(salle));
    }

    @Operation(summary = "Mettre à jour une salle existante")
    @PutMapping("/{id}")
    public ResponseEntity<Salle> update(@PathVariable Integer id, @RequestBody Salle salle) {
        if (salleService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        salle.setIdSalle(id); // Vérifie le nom de ton champ ID (idSalle)
        return ResponseEntity.ok(salleService.save(salle));
    }

    @Operation(summary = "Supprimer une salle")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (salleService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        salleService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}