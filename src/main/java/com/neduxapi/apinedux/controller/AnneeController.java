package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.services.AnneeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/annees")
@CrossOrigin("*")
@Tag(name = "Années Scolaires", description = "Gestion des années universitaires (ex: 2025-2026)")
@SecurityRequirement(name = "bearerAuth")
public class AnneeController {

    @Autowired
    private AnneeService anneeService;

    @Operation(summary = "Récupérer toutes les années")
    @GetMapping
    public List<Annee> getAll() {
        return anneeService.findAll();
    }

    @Operation(summary = "Récupérer une année par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Annee> getById(@PathVariable Integer id) {
        Annee annee = anneeService.findById(id);
        return annee != null ? ResponseEntity.ok(annee) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer ou mettre à jour une année")
    @ApiResponse(responseCode = "200", description = "Année enregistrée avec succès")
    @PostMapping
    public Annee create(@RequestBody Annee annee) {
        return anneeService.save(annee);
    }

    @Operation(summary = "Supprimer une année")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        anneeService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}