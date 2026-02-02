package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Justificatif;
import com.neduxapi.apinedux.services.AnneeService;
import com.neduxapi.apinedux.services.JustificatifService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/justificatif")
@CrossOrigin("*")
@Tag(name = "Justificatif", description = "Gestion des justificatifs")
@SecurityRequirement(name = "bearerAuth")
public class JustificatifController {

    @Autowired
    private JustificatifService justificatifService;

    @Operation(summary = "Récupérer tous les justificatifs")
    @GetMapping
    public List<Justificatif> getAll() {
        return justificatifService.findAll();
    }

    @Operation(summary = "Récupérer un justificatif par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Justificatif> getById(@PathVariable Integer id) {
        Justificatif justificatif = justificatifService.findById(id);
        return justificatif != null ? ResponseEntity.ok(justificatif) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer ou mettre à jour un justificatif")
    @ApiResponse(responseCode = "200", description = "Justificatif enregistré avec succès")
    @PostMapping
    public Justificatif create(@RequestBody Justificatif justificatif) {
        return justificatifService.save(justificatif);
    }

    @Operation(summary = "Supprimer une année")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        justificatifService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}