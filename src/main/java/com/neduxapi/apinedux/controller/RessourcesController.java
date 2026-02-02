package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Ressources;
import com.neduxapi.apinedux.services.AnneeService;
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
@Tag(name = "Ressources", description = "Gestion des ressources")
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

    @Operation(summary = "Créer ou mettre à jour une ressource")
    @ApiResponse(responseCode = "200", description = "Ressource enregistrée avec succès")
    @PostMapping
    public Ressources create(@RequestBody Ressources ressources) {
        return ressourcesService.save(ressources);
    }

    @Operation(summary = "Supprimer une ressource")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        ressourcesService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}