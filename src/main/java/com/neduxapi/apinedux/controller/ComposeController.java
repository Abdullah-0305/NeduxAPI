package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Compose;
import com.neduxapi.apinedux.services.AnneeService;
import com.neduxapi.apinedux.services.ComposeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compose")
@CrossOrigin("*")
@Tag(name = "Compose", description = "Gestion des composition des assos")
@SecurityRequirement(name = "bearerAuth")
public class ComposeController {

    @Autowired
    private ComposeService composeService;

    @Operation(summary = "Récupérer toutes les compositions")
    @GetMapping
    public List<Compose> getAll() {
        return composeService.findAll();
    }

    @Operation(summary = "Récupérer une composition par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Compose> getById(@PathVariable Integer id) {
        Compose compose = composeService.findById(id);
        return compose != null ? ResponseEntity.ok(compose) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer ou mettre à jour une composition")
    @ApiResponse(responseCode = "200", description = "Composition enregistrée avec succès")
    @PostMapping
    public Compose create(@RequestBody Compose compose) {
        return composeService.save(compose);
    }

    @Operation(summary = "Supprimer une composition")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        composeService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}