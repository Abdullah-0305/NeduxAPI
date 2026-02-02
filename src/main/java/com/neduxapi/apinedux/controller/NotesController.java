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
@RequestMapping("/api/notes")
@CrossOrigin("*")
@Tag(name = "Notes", description = "Gestion des notes")
@SecurityRequirement(name = "bearerAuth")
public class NotesController {

    @Autowired
    private AnneeService anneeService;

    @Operation(summary = "Récupérer toutes les notes")
    @GetMapping
    public List<Annee> getAll() {
        return anneeService.findAll();
    }

    @Operation(summary = "Récupérer une note par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Annee> getById(@PathVariable Integer id) {
        Annee annee = anneeService.findById(id);
        return annee != null ? ResponseEntity.ok(annee) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer ou mettre à jour une note")
    @ApiResponse(responseCode = "200", description = "Note enregistrée avec succès")
    @PostMapping
    public Annee create(@RequestBody Annee annee) {
        return anneeService.save(annee);
    }

    @Operation(summary = "Supprimer une note")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        anneeService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}