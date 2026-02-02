package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Assiduite;
import com.neduxapi.apinedux.services.AnneeService;
import com.neduxapi.apinedux.services.AssiduiteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assiduite")
@CrossOrigin("*")
@Tag(name = "Assiduite", description = "Gestion des assiduités")
@SecurityRequirement(name = "bearerAuth")
public class AssiduiteController {

    @Autowired
    private AssiduiteService assiduiteService;

    @Operation(summary = "Récupérer toutes les assiduités")
    @GetMapping
    public List<Assiduite> getAll() {
        return assiduiteService.findAll();
    }

    @Operation(summary = "Récupérer une assiduité par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Assiduite> getById(@PathVariable Integer id) {
        Assiduite assiduite = assiduiteService.findById(id);
        return assiduite != null ? ResponseEntity.ok(assiduite) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer ou mettre à jour une assiduite")
    @ApiResponse(responseCode = "200", description = "Assiduité enregistrée avec succès")
    @PostMapping
    public Assiduite create(@RequestBody Assiduite assiduite) {
        return assiduiteService.save(assiduite);
    }

    @Operation(summary = "Supprimer une assiduité")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        assiduiteService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}