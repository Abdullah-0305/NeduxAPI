package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.services.EtudiantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants") // Pluriel pour respecter les standards REST
@CrossOrigin("*")
@Tag(name = "Etudiant", description = "Gestion des étudiants et de leurs affectations")
@SecurityRequirement(name = "bearerAuth")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @Operation(summary = "Récupérer tous les étudiants", description = "Retourne la liste complète des étudiants avec leurs informations utilisateur.")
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

    // --- NOUVEAUX ENDPOINTS UTILES ---

    @Operation(summary = "Rechercher par numéro étudiant", description = "Pratique pour retrouver un dossier spécifique rapidement.")
    @GetMapping("/search")
    public ResponseEntity<List<Etudiant>> getByNumero(@PathVariable Integer idEtablissement) {
        // Tu devras ajouter cette méthode dans ton Service/Repository
        List<Etudiant> etudiant = etudiantService.findByEtablissement(idEtablissement);
        return etudiant != null ? ResponseEntity.ok(etudiant) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Lister les étudiants d'une classe", description = "Retourne tous les étudiants appartenant à l'ID de classe spécifié et l'ID de l'établissement.")
    @GetMapping("/classe/{idClasse}")
    public List<Etudiant> getByClasse(@PathVariable Integer idClasse, @PathVariable Integer idEtablissement ) {
        // On utilise la méthode de filtrage par classe qu'on a vue plus tôt
        return etudiantService.findByClasseAndEtablissement(idClasse, idEtablissement);
    }

    // ---------------------------------

    @Operation(summary = "Mettre à jour un étudiant")
    @ApiResponse(responseCode = "200", description = "Etudiant mis à jour avec succès")
    @ApiResponse(responseCode = "404", description = "Etudiant non trouvé")
    @PutMapping("/{id}")
    public ResponseEntity<Etudiant> update(@PathVariable Integer id, @RequestBody Etudiant etudiant) {
        if (etudiantService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        etudiant.setIdUtilisateur(id);
        return ResponseEntity.ok(etudiantService.save(etudiant));
    }

    @Operation(summary = "Supprimer un étudiant")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (etudiantService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        etudiantService.delete(id);
        return ResponseEntity.noContent().build(); // 204 No Content est plus standard pour un Delete
    }
}