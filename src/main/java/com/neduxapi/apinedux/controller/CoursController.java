package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Cours;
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
@RequestMapping("/api/cours") // Le nom est déjà au pluriel, c'est parfait
@CrossOrigin("*")
@Tag(name = "Cours", description = "Gestion des séances de cours et de l'emploi du temps")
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

    // --- ENDPOINTS DE FILTRAGE (EMPLOI DU TEMPS) ---

    @Operation(summary = "Lister les cours d'une classe", description = "Indispensable pour l'emploi du temps des étudiants.")
    @GetMapping("/classe/{idClasse}")
    public List<Cours> getByClasse(@PathVariable Integer idClasse) {
        // Appelle repository.findByClasse_IdClasse(idClasse)
        return coursService.findByClasse(idClasse);
    }

    @Operation(summary = "Lister les cours d'un professeur", description = "Indispensable pour l'emploi du temps du prof.")
    @GetMapping("/prof/{idProf}")
    public List<Cours> getByProf(@PathVariable Integer idProf) {
        // Appelle repository.findByProf_IdUtilisateur(idProf)
        return coursService.findByProf(idProf);
    }

    // ----------------------------------------------

    @Operation(summary = "Créer un nouveau cours")
    @ApiResponse(responseCode = "201", description = "Cours créé avec succès")
    @PostMapping
    public ResponseEntity<Cours> create(@RequestBody Cours cours) {
        return ResponseEntity.status(201).body(coursService.save(cours));
    }

    @Operation(summary = "Mettre à jour un cours")
    @PutMapping("/{id}")
    public ResponseEntity<Cours> update(@PathVariable Integer id, @RequestBody Cours cours) {
        if (coursService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        cours.setIdCours(id); // Vérifie que le champ ID s'appelle idCours
        return ResponseEntity.ok(coursService.save(cours));
    }

    @Operation(summary = "Supprimer un cours")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (coursService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        coursService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}