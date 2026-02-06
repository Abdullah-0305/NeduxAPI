package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Justificatif;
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
@RequestMapping("/api/justificatifs") // Pluriel standard
@CrossOrigin("*")
@Tag(name = "Justificatif", description = "Gestion des documents justificatifs d'absence")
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

    // --- ENDPOINTS MÉTIER ---

    @Operation(summary = "Lister les justificatifs d'un étudiant")
    @GetMapping("/etudiant/{idEtudiant}")
    public List<Justificatif> getByEtudiant(@PathVariable Integer idEtudiant) {
        // À ajouter dans ton service : appelle repository.findByEtudiant_IdUtilisateur(idEtudiant)
        return justificatifService.findByEtudiant(idEtudiant);
    }

    @Operation(summary = "Lister par statut", description = "Permet de voir les justificatifs 'EN_ATTENTE', 'VALIDE' ou 'REFUSE'")
    @GetMapping("/statut/{statut}")
    public List<Justificatif> getByStatut(@PathVariable String statut) {
        return justificatifService.findByStatut(statut);
    }

    // -----------------------

    @Operation(summary = "Déposer un nouveau justificatif")
    @ApiResponse(responseCode = "201", description = "Justificatif créé avec succès")
    @PostMapping
    public ResponseEntity<Justificatif> create(@RequestBody Justificatif justificatif) {
        return ResponseEntity.status(201).body(justificatifService.save(justificatif));
    }

    @Operation(summary = "Mettre à jour un justificatif (ex: changer le statut)")
    @PutMapping("/{id}")
    public ResponseEntity<Justificatif> update(@PathVariable Integer id, @RequestBody Justificatif justificatif) {
        if (justificatifService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        justificatif.setIdJustificatif(id); // Vérifie le nom du champ ID
        return ResponseEntity.ok(justificatifService.save(justificatif));
    }

    @Operation(summary = "Supprimer un justificatif")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (justificatifService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        justificatifService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}