package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Classe;
import com.neduxapi.apinedux.entities.Etablissement;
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
@RequestMapping("/api/classes") // Standardisation pluriel
@CrossOrigin("*")
@Tag(name = "Classe", description = "Gestion des classes et des affectations pédagogiques")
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

    @Operation(summary = "Créer une nouvelle classe")
    @PostMapping("/{idEtablissement}")
    public ResponseEntity<Classe> create(
            @PathVariable Integer idEtablissement,
            @RequestBody Classe classe) {

        // 1. On lie l'établissement via l'ID de l'URL
        Etablissement etab = new Etablissement();
        etab.setIdEtablissement(idEtablissement);
        classe.setEtablissement(etab);

        // 2. Optionnel : Tu peux aussi lier l'année active ici si ton service ne le fait pas
        // Annee anneeActive = anneeService.findActive();
        // classe.setAnnee(anneeActive);

        return ResponseEntity.status(201).body(classeService.save(classe));
    }

    @Operation(summary = "Mettre à jour une classe existante")
    @PutMapping("/{id}")
    public ResponseEntity<Classe> update(@PathVariable Integer id, @RequestBody Classe classe) {
        if (classeService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        classe.setIdClasse(id); // On s'assure que l'ID est bien celui de l'URL
        return ResponseEntity.ok(classeService.save(classe));
    }

    @Operation(summary = "Supprimer une classe")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (classeService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        classeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}