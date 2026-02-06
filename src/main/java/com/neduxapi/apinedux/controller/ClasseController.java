package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Classe;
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

    // --- ENDPOINTS MÉTIER AJOUTÉS ---

    @Operation(summary = "Lister les classes par Filière", description = "Permet de filtrer les classes appartenant à une filière spécifique (ex: L3 Info)")
    @GetMapping("/filiere/{idFiliere}")
    public List<Classe> getByFiliere(@PathVariable Integer idFiliere) {
        // Tu devras ajouter cette méthode dans ton ClasseService
        return classeService.findByFiliere(idFiliere);
    }

    @Operation(summary = "Lister les classes par Année Scolaire")
    @GetMapping("/annee/{idAnnee}")
    public List<Classe> getByAnnee(@PathVariable Integer idAnnee) {
        // Tu devras ajouter cette méthode dans ton ClasseService
        return classeService.findByAnnee(idAnnee);
    }

    // --------------------------------

    @Operation(summary = "Créer une nouvelle classe")
    @ApiResponse(responseCode = "201", description = "Classe créée avec succès")
    @PostMapping
    public Classe create(@RequestBody Classe classe) {
        return classeService.save(classe);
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