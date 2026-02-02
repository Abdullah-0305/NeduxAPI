package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Salle;
import com.neduxapi.apinedux.services.AnneeService;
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
@RequestMapping("/api/salle")
@CrossOrigin("*")
@Tag(name = "Salles", description = "Gestion des salles")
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

    @Operation(summary = "Créer ou mettre à jour une salle")
    @ApiResponse(responseCode = "200", description = "Salle enregistrée avec succès")
    @PostMapping
    public Salle create(@RequestBody Salle salle) {
        return salleService.save(salle);
    }

    @Operation(summary = "Supprimer une salle")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        salleService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}