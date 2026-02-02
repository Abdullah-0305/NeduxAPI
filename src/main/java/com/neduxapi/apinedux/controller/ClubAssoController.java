package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.ClubAsso;
import com.neduxapi.apinedux.services.AnneeService;
import com.neduxapi.apinedux.services.ClasseService;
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
@RequestMapping("/api/clubAsso")
@CrossOrigin("*")
@Tag(name = "Club Asso", description = "Gestion des club assos")
@SecurityRequirement(name = "bearerAuth")
public class ClubAssoController {

    @Autowired
    private ClubAssoService clubAssoService;

    @Operation(summary = "Récupérer tous les clubs")
    @GetMapping
    public List<ClubAsso> getAll() {
        return clubAssoService.findAll();
    }

    @Operation(summary = "Récupérer une année par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<ClubAsso> getById(@PathVariable Integer id) {
        ClubAsso clubAsso = clubAssoService.findById(id);
        return clubAsso != null ? ResponseEntity.ok(clubAsso) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer ou mettre à jour un club")
    @ApiResponse(responseCode = "200", description = "Club enregistrée avec succès")
    @PostMapping
    public ClubAsso create(@RequestBody ClubAsso clubAsso) {
        return clubAssoService.save(clubAsso);
    }

    @Operation(summary = "Supprimer un club")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        clubAssoService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}