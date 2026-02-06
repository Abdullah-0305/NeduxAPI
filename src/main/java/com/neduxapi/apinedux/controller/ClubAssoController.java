package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.ClubAsso;
import com.neduxapi.apinedux.services.ClubAssoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clubs") // Pluriel plus propre
@CrossOrigin("*")
@Tag(name = "Club Asso", description = "Gestion des clubs et associations étudiantes")
@SecurityRequirement(name = "bearerAuth")
public class ClubAssoController {

    @Autowired
    private ClubAssoService clubAssoService;

    @Operation(summary = "Récupérer tous les clubs")
    @GetMapping
    public List<ClubAsso> getAll() {
        return clubAssoService.findAll();
    }

    @Operation(summary = "Récupérer un club par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<ClubAsso> getById(@PathVariable Integer id) {
        ClubAsso clubAsso = clubAssoService.findById(id);
        return clubAsso != null ? ResponseEntity.ok(clubAsso) : ResponseEntity.notFound().build();
    }

    // --- ENDPOINT MÉTIER ---

    @Operation(summary = "Rechercher par thématique", description = "Filtre les clubs par catégorie (ex: Sport, Musique, Tech)")
    @GetMapping("/thematique/{thematique}")
    public List<ClubAsso> getByThematique(@PathVariable String thematique) {
        return clubAssoService.findByThematique(thematique);
    }

    // -----------------------

    @Operation(summary = "Créer un nouveau club")
    @ApiResponse(responseCode = "201", description = "Club créé avec succès")
    @PostMapping
    public ClubAsso create(@RequestBody ClubAsso clubAsso) {
        return clubAssoService.save(clubAsso);
    }

    @Operation(summary = "Mettre à jour un club existant")
    @PutMapping("/{id}")
    public ResponseEntity<ClubAsso> update(@PathVariable Integer id, @RequestBody ClubAsso clubAsso) {
        if (clubAssoService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        clubAsso.setIdClub(id); // On s'assure que c'est le bon ID
        return ResponseEntity.ok(clubAssoService.save(clubAsso));
    }

    @Operation(summary = "Supprimer un club")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (clubAssoService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        clubAssoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}