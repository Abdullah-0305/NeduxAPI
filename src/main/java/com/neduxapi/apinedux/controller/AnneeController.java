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
@Tag(name = "Années Scolaires", description = "Gestion des cycles universitaires")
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

    @Operation(summary = "Créer une nouvelle année scolaire")
    @ApiResponse(responseCode = "201", description = "Année créée avec succès")
    @PostMapping
    public Annee create(@RequestBody Annee annee) {
        return anneeService.save(annee);
    }

    @Operation(summary = "Mettre à jour une année existante")
    @PutMapping("/{id}")
    public ResponseEntity<Annee> update(@PathVariable Integer id, @RequestBody Annee annee) {
        if (anneeService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        annee.setId(id);
        return ResponseEntity.ok(anneeService.save(annee));
    }

    @Operation(summary = "Supprimer une année")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (anneeService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        anneeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}