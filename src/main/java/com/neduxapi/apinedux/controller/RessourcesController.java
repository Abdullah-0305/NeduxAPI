package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Ressources;
import com.neduxapi.apinedux.services.RessourcesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ressources")
@CrossOrigin("*")
@Tag(name = "Ressources", description = "Gestion des modules et matières d'enseignement")
@SecurityRequirement(name = "bearerAuth")
public class RessourcesController {

    @Autowired
    private RessourcesService ressourcesService;

    @Operation(summary = "Récupérer toutes les ressources")
    @GetMapping
    public List<Ressources> getAll() {
        return ressourcesService.findAll();
    }

    @Operation(summary = "Récupérer une ressource par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Ressources> getById(@PathVariable Integer id) {
        Ressources ressources = ressourcesService.findById(id);
        return ressources != null ? ResponseEntity.ok(ressources) : ResponseEntity.notFound().build();
    }

    // --- ENDPOINTS MÉTIER ---

    @Operation(summary = "Lister les ressources par Filière", description = "Permet de voir les matières enseignées dans une filière précise.")
    @GetMapping("/filiere/{idFiliere}")
    public List<Ressources> getByFiliere(@PathVariable Integer idFiliere) {
        // Appelle repository.findByFiliere_IdFiliere(idFiliere)
        return ressourcesService.findByFiliere(idFiliere);
    }

    // -----------------------

    @Operation(summary = "Créer une nouvelle ressource")
    @ApiResponse(responseCode = "201", description = "Ressource créée avec succès")
    @PostMapping
    public ResponseEntity<Ressources> create(@RequestBody Ressources ressources) {
        return ResponseEntity.status(201).body(ressourcesService.save(ressources));
    }

    @Operation(summary = "Mettre à jour une ressource existante")
    @PutMapping("/{id}")
    public ResponseEntity<Ressources> update(@PathVariable Integer id, @RequestBody Ressources ressources) {
        if (ressourcesService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        ressources.setIdRessources(id); // Vérifie le nom exact de ton champ ID
        return ResponseEntity.ok(ressourcesService.save(ressources));
    }

    @Operation(summary = "Supprimer une ressource")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (ressourcesService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        ressourcesService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}