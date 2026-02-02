package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Cours;
import com.neduxapi.apinedux.services.AnneeService;
import com.neduxapi.apinedux.services.CoursService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cours")
@CrossOrigin("*")
@Tag(name = "Cours", description = "Gestion des cours")
@SecurityRequirement(name = "bearerAuth")
public class CoursController {

    @Autowired
    private CoursService coursService;

    @Operation(summary = "Récupérer tous les cours")
    @GetMapping
    public List<Cours> getAll() {
        return coursService.findAll();
    }

    @Operation(summary = "Récupérer un cours par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Cours> getById(@PathVariable Integer id) {
        Cours cours = coursService.findById(id);
        return cours != null ? ResponseEntity.ok(cours) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer ou mettre à jour un cours")
    @ApiResponse(responseCode = "200", description = "Cours enregistré avec succès")
    @PostMapping
    public Cours create(@RequestBody Cours cours) {
        return coursService.save(cours);
    }

    @Operation(summary = "Supprimer un cours")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        coursService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}