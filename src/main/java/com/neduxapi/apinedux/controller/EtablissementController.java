package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Etablissement;
import com.neduxapi.apinedux.services.EtablissementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etablissements")
@CrossOrigin("*")
@Tag(name = "Etablissement", description = "Gestion des informations de l'institution")
@SecurityRequirement(name = "bearerAuth")
public class EtablissementController {

    @Autowired
    private EtablissementService etablissementService;

    @Operation(summary = "Récupérer la liste des établissements", description = "Utile si ton application gère plusieurs campus.")
    @GetMapping
    public List<Etablissement> getAll() {
        return etablissementService.findAll();
    }

    @Operation(summary = "Récupérer un établissement par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Etablissement> getById(@PathVariable Integer id) {
        Etablissement etab = etablissementService.findById(id);
        return etab != null ? ResponseEntity.ok(etab) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Rechercher par code", description = "Permet de vérifier les détails d'une école via son code d'inscription.")
    @GetMapping("/code/{code}")
    public ResponseEntity<Etablissement> getByCode(@PathVariable String code) {
        return etablissementService.findByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Créer un nouvel établissement")
    @ApiResponse(responseCode = "201", description = "Etablissement créé avec succès")
    @PostMapping
    public ResponseEntity<Etablissement> create(@RequestBody Etablissement etab) {
        return ResponseEntity.status(201).body(etablissementService.save(etab));
    }

    @Operation(summary = "Mettre à jour les infos de l'établissement")
    @PutMapping("/{id}")
    public ResponseEntity<Etablissement> update(@PathVariable Integer id, @RequestBody Etablissement etab) {
        if (etablissementService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        etab.setIdEtablissement(id);
        return ResponseEntity.ok(etablissementService.save(etab));
    }

    @Operation(summary = "Supprimer un établissement", description = "Attention : cela peut impacter les utilisateurs liés.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (etablissementService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        etablissementService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}