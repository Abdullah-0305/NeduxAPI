package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Admin;
import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.services.AdminService;
import com.neduxapi.apinedux.services.AnneeService;
import com.neduxapi.apinedux.services.EtudiantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiant")
@CrossOrigin("*")
@Tag(name = "Etudiant", description = "Gestion des étudiants")
@SecurityRequirement(name = "bearerAuth")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @Operation(summary = "Récupérer tous les étudiants")
    @GetMapping
    public List<Etudiant> getAll() {
        return etudiantService.findAll();
    }

    @Operation(summary = "Récupérer un étudiant par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> getById(@PathVariable Integer id) {
        Etudiant etudiant = etudiantService.findById(id);
        return etudiant != null ? ResponseEntity.ok(etudiant) : ResponseEntity.notFound().build();
    }

    @Operation(
            summary = "Mettre à jour un étudiant",
            description = "Met à jour les informations d'un étudiant existant. L'ID doit être présent dans l'objet envoyé."
    )
    @ApiResponse(responseCode = "200", description = "Etudiant mis à jour avec succès")
    @ApiResponse(responseCode = "404", description = "Etudiant non trouvé")
    @PutMapping("/{id}") // On utilise PUT pour la mise à jour
    public ResponseEntity<Etudiant> update(@PathVariable Integer id, @RequestBody Etudiant etudiant) {
        // On vérifie si l'admin existe avant de mettre à jour
        if (etudiantService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        // On s'assure que l'ID de l'objet est celui de l'URL
        etudiant.setIdUtilisateur(id);

        return ResponseEntity.ok(etudiantService.save(etudiant));
    }

    @Operation(summary = "Supprimer un étudiant")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        etudiantService.delete(id);
        return ResponseEntity.ok().build();
    }
}