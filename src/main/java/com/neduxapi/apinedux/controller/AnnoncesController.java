package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Annonces;
import com.neduxapi.apinedux.services.AnneeService;
import com.neduxapi.apinedux.services.AnnoncesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/annonces")
@CrossOrigin("*")
@Tag(name = "Annonces", description = "Gestion des annonces")
@SecurityRequirement(name = "bearerAuth")
public class AnnoncesController {

    @Autowired
    private AnnoncesService annoncesService;

    @Operation(summary = "Récupérer toutes les annonces")
    @GetMapping
    public List<Annonces> getAll() {
        return annoncesService.findAll();
    }

    @Operation(summary = "Récupérer une annonce par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Annonces> getById(@PathVariable Integer id) {
        Annonces annonces = annoncesService.findById(id);
        return annonces != null ? ResponseEntity.ok(annonces) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer ou mettre à jour une annonce")
    @ApiResponse(responseCode = "200", description = "Annonces enregistrée avec succès")
    @PostMapping
    public Annonces create(@RequestBody Annonces annonces) {
        return annoncesService.save(annonces);
    }

    @Operation(summary = "Supprimer une annonce")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        annoncesService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}