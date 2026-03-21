package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.AbsenceResponseDTO;
import com.neduxapi.apinedux.dto.AssiduiteRequestDTO;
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
@RequestMapping("/api/assiduitees")
@CrossOrigin("*")
@Tag(name = "Absences", description = "Gestion des absences")
@SecurityRequirement(name = "bearerAuth")
public class AssiduiteController {

    @Autowired
    private AssiduiteService assiduiteService;

    @Operation(summary = "Récupérer toutes les absences (WPF)")
    @GetMapping
    public List<AbsenceResponseDTO> getAll() {
        return assiduiteService.listerToutesAbsencesDTO();
    }

    @Operation(summary = "Lister toutes les absences d'un établissement (WPF)")
    @GetMapping("/etablissement/{idEtab}")
    public List<AbsenceResponseDTO> getByEtab(@PathVariable Integer idEtab) {
        return assiduiteService.listerAbsencesDTO(idEtab);
    }

    @Operation(summary = "Lister les absences filtrées par classe (WPF)")
    @GetMapping("/classe/{idClasse}/etablissement/{idEtab}")
    public List<AbsenceResponseDTO> getByClasseAndEtab(
            @PathVariable Integer idClasse,
            @PathVariable Integer idEtab) {
        return assiduiteService.listerAbsencesParClasseDTO(idClasse, idEtab);
    }

    @Operation(
            summary = "Enregistrer une absence (WPF)",
            description = "Crée une nouvelle absence. **Valeurs acceptées pour le statut :** 'Non justifiée', 'Justifiée', 'En attente'."
    )
    @ApiResponse(responseCode = "201", description = "Absence créée avec succès")
    @ApiResponse(responseCode = "400", description = "Statut invalide ou données manquantes")
    @PostMapping
    public ResponseEntity<?> create(@RequestBody AssiduiteRequestDTO dto) {
        try {
            Assiduite saved = assiduiteService.saveFromDTO(dto);
            return ResponseEntity.status(201).body(assiduiteService.mapToDTO(saved));
        } catch (IllegalArgumentException e) {
            // Capture l'erreur de validation du statut lancée par le service
            return ResponseEntity.badRequest().body("Erreur de validation : " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Erreur lors de la création : " + e.getMessage());
        }
    }

    @Operation(summary = "Mettre à jour une absence (ex: Justifier)")
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody Assiduite assiduite) {
        if (assiduiteService.findById(id) == null) return ResponseEntity.notFound().build();
        assiduite.setIdAssiduite(id);
        Assiduite saved = assiduiteService.save(assiduite);
        return ResponseEntity.ok(assiduiteService.mapToDTO(saved));
    }

    @Operation(summary = "Supprimer une absence")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (assiduiteService.findById(id) == null) return ResponseEntity.notFound().build();
        assiduiteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Mettre à jour uniquement le statut d'une absence (WPF)")
    @PatchMapping("/{id}/statut")
    public ResponseEntity<?> updateStatut(@PathVariable Integer id, @RequestBody String nouveauStatut) {
        try {
            // Note : Si le front envoie juste une String brute,
            // certains clients ajoutent des guillemets en trop, on les nettoie au cas où.
            String statutPropre = nouveauStatut.replace("\"", "");

            AbsenceResponseDTO updated = assiduiteService.updateStatut(id, statutPropre);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }

    @Operation(summary = "Lister les absences d'un étudiant spécifique (Vue Étudiant WPF)")
    @GetMapping("/etudiant/{idEtudiant}")
    public List<AbsenceResponseDTO> getByEtudiant(@PathVariable Integer idEtudiant) {
        return assiduiteService.listerAbsencesParEtudiantDTO(idEtudiant);
    }
}