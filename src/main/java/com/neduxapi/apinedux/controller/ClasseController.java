package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Classe;
import com.neduxapi.apinedux.services.AnneeService;
import com.neduxapi.apinedux.services.ClasseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classe")
@CrossOrigin("*")
@Tag(name = "Classe", description = "Gestion des classes")
@SecurityRequirement(name = "bearerAuth")
public class ClasseController {

    @Autowired
    private ClasseService classeService;

    @Operation(summary = "Récupérer toutes les classes")
    @GetMapping
    public List<Classe> getAll() {
        return classeService.findAll();
    }

    @Operation(summary = "Récupérer une classe par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Classe> getById(@PathVariable Integer id) {
        Classe classe = classeService.findById(id);
        return classe != null ? ResponseEntity.ok(classe) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer ou mettre à jour une classe")
    @ApiResponse(responseCode = "200", description = "Classe enregistrée avec succès")
    @PostMapping
    public Classe create(@RequestBody Classe classe) {
        return classeService.save(classe);
    }

    @Operation(summary = "Supprimer une classe")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        classeService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}