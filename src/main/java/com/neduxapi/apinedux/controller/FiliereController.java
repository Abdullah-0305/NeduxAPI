package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Filiere;
import com.neduxapi.apinedux.services.AnneeService;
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
@Tag(name = "Filière", description = "Gestion des filières")
@SecurityRequirement(name = "bearerAuth")
public class FiliereController {

    @Autowired
    private FiliereService filiereService;

    @Operation(summary = "Récupérer toutes les filières")
    @GetMapping
    public List<Filiere> getAll() {
        return filiereService.findAll();
    }

    @Operation(summary = "Récupérer une année par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Filiere> getById(@PathVariable Integer id) {
        Filiere filiere = filiereService.findById(id);
        return filiere != null ? ResponseEntity.ok(filiere) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer ou mettre à jour une filière")
    @ApiResponse(responseCode = "200", description = "Filière enregistrée avec succès")
    @PostMapping
    public Filiere create(@RequestBody Filiere filiere) {
        return filiereService.save(filiere);
    }

    @Operation(summary = "Supprimer une filière")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        filiereService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}