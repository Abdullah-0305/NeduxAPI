package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Evalue;
import com.neduxapi.apinedux.services.AnneeService;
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
@RequestMapping("/api/evalue")
@CrossOrigin("*")
@Tag(name = "Evalue", description = "Gestion des évaluations")
@SecurityRequirement(name = "bearerAuth")
public class EvalueController {

    @Autowired
    private EvalueService evalueService;

    @Operation(summary = "Récupérer toutes les évaluations")
    @GetMapping
    public List<Evalue> getAll() {
        return evalueService.findAll();
    }

    @Operation(summary = "Récupérer une évaluation par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Evalue> getById(@PathVariable Integer id) {
        Evalue evalue = evalueService.findById(id);
        return evalue != null ? ResponseEntity.ok(evalue) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer ou mettre à jour une évaluation")
    @ApiResponse(responseCode = "200", description = "Evaluation enregistrée avec succès")
    @PostMapping
    public Evalue create(@RequestBody Evalue evalue) {
        return evalueService.save(evalue);
    }

    @Operation(summary = "Supprimer une évaluation")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        evalueService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}