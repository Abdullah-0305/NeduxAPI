package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Evalue;
import com.neduxapi.apinedux.services.EvalueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evaluations") // Pluriel pour le standard
@CrossOrigin("*")
@Tag(name = "Evalue", description = "Gestion des notes et des évaluations")
@SecurityRequirement(name = "bearerAuth")
public class EvalueController {

    @Autowired
    private EvalueService evalueService;

    @Operation(summary = "Récupérer toutes les notes enregistrées")
    @GetMapping
    public List<Evalue> getAll() {
        return evalueService.findAll();
    }

    @Operation(summary = "Récupérer une note par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Evalue> getById(@PathVariable Integer id) {
        Evalue evalue = evalueService.findById(id);
        return evalue != null ? ResponseEntity.ok(evalue) : ResponseEntity.notFound().build();
    }

    // --- ENDPOINTS MÉTIER (BULLETIN DE NOTES) ---

    @Operation(summary = "Lister les notes d'un étudiant", description = "Permet de générer le bulletin de notes d'un élève.")
    @GetMapping("/etudiant/{idEtudiant}")
    public List<Evalue> getByEtudiant(@PathVariable Integer idEtudiant) {
        // Appelle repository.findByEtudiant_IdUtilisateur(idEtudiant)
        return evalueService.findByEtudiant(idEtudiant);
    }

    @Operation(summary = "Lister les notes pour une matière", description = "Utile pour voir les résultats d'un groupe sur un module précis.")
    @GetMapping("/ressource/{idRessource}")
    public List<Evalue> getByRessource(@PathVariable Integer idRessource) {
        // Appelle repository.findByRessource_IdRessource(idRessource)
        return evalueService.findByRessource(idRessource);
    }

    // --------------------------------------------

    @Operation(summary = "Enregistrer une nouvelle note")
    @ApiResponse(responseCode = "201", description = "Note enregistrée avec succès")
    @PostMapping
    public ResponseEntity<Evalue> create(@RequestBody Evalue evalue) {
        return ResponseEntity.status(201).body(evalueService.save(evalue));
    }

    @Operation(summary = "Modifier une note existante")
    @PutMapping("/{id}")
    public ResponseEntity<Evalue> update(@PathVariable Integer id, @RequestBody Evalue evalue) {
        if (evalueService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        evalue.setId(id); // Assure-toi que le champ s'appelle 'id' ou 'idEvalue'
        return ResponseEntity.ok(evalueService.save(evalue));
    }

    @Operation(summary = "Supprimer une note")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (evalueService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        evalueService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}