package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.SOccupe;
import com.neduxapi.apinedux.services.AnneeService;
import com.neduxapi.apinedux.services.SOccupeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/occupe")
@CrossOrigin("*")
@Tag(name = "Occupe", description = "Gestion des occupations des filières")
@SecurityRequirement(name = "bearerAuth")
public class SOccupeController {

    @Autowired
    private SOccupeService sOccupeService;

    @Operation(summary = "Récupérer toutes les occupations")
    @GetMapping
    public List<SOccupe> getAll() {
        return sOccupeService.findAll();
    }

    @Operation(summary = "Récupérer une occupation par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<SOccupe> getById(@PathVariable Integer id) {
        SOccupe occupation = sOccupeService.findById(id);
        return occupation != null ? ResponseEntity.ok(occupation) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer ou mettre à jour une occupation")
    @ApiResponse(responseCode = "200", description = "Occupation enregistrée avec succès")
    @PostMapping
    public SOccupe create(@RequestBody SOccupe occupation) {
        return sOccupeService.save(occupation);
    }

    @Operation(summary = "Supprimer une occupation")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        sOccupeService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}