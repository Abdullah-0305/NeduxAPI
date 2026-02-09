package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Assiduite;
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
@RequestMapping("/api/assiduitees") // Standardisation au pluriel
@CrossOrigin("*")
@Tag(name = "Assiduite", description = "Gestion des absences, retards et justificatifs")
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

    // --- ENDPOINTS MÉTIER INDISPENSABLES ---

    @Operation(summary = "Lister les absences d'un étudiant", description = "Permet d'afficher le dossier d'assiduité complet d'un élève.")
    @GetMapping("/absences/{idEtudiant}")
    public List<Assiduite> getByEtablissement(@PathVariable Integer idEtablissement) {
        // À ajouter dans ton service
        return assiduiteService.listerParEtablissement(idEtablissement);
    }

    @Operation(summary = "Lister les absences d'un étudiant", description = "Permet d'afficher le dossier d'assiduité complet d'un élève.")
    @GetMapping("/absences-by-classe/{idEtudiant}")
    public List<Assiduite> getByEtablissementAndClasse(@PathVariable Integer idEtablissement, @PathVariable Integer idClasse) {
        // À ajouter dans ton service
        return assiduiteService.listerParClasseEtEtablissement(idClasse, idClasse);
    }

    // ---------------------------------------

    @Operation(summary = "Enregistrer une nouvelle absence/retard")
    @ApiResponse(responseCode = "201", description = "Assiduité créée")
    @PostMapping
    public Assiduite create(@RequestBody Assiduite assiduite) {
        return assiduiteService.save(assiduite);
    }

    @Operation(summary = "Mettre à jour une assiduité (ex: ajouter un justificatif)")
    @PutMapping("/{id}")
    public ResponseEntity<Assiduite> update(@PathVariable Integer id, @RequestBody Assiduite assiduite) {
        if (assiduiteService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        assiduite.setIdAssiduite(id); // Vérifie que le nom du champ ID est bien idAssiduite
        return ResponseEntity.ok(assiduiteService.save(assiduite));
    }

    @Operation(summary = "Supprimer un enregistrement d'assiduité")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (assiduiteService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        assiduiteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}