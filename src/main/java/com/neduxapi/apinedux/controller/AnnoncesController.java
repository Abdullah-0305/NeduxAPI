package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Annonces;
import com.neduxapi.apinedux.services.AnnoncesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/annonces")
@CrossOrigin("*")
@Tag(name = "Annonces", description = "Gestion du tableau d'affichage numérique")
@SecurityRequirement(name = "bearerAuth")
public class AnnoncesController {

    @Autowired
    private AnnoncesService annoncesService;

    @Operation(summary = "Récupérer toutes les annonces", description = "Liste exhaustive de toutes les annonces stockées.")
    @GetMapping
    public List<Annonces> getAll() {
        return annoncesService.findAll();
    }

    @Operation(summary = "Récupérer les annonces actives", description = "Filtre les annonces dont la date d'expiration n'est pas passée.")
    @GetMapping("/actives")
    public List<Annonces> getActives() {
        return annoncesService.findActiveAnnonces();
    }

    @Operation(summary = "Récupérer une annonce par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Annonces> getById(@PathVariable Integer id) {
        Annonces annonce = annoncesService.findById(id);
        return annonce != null ? ResponseEntity.ok(annonce) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer une nouvelle annonce", description = "Enregistre une annonce avec sa priorité et sa cible.")
    @ApiResponse(responseCode = "200", description = "Annonce créée avec succès")
    @PostMapping
    public Annonces create(@RequestBody Annonces annonce) {
        return annoncesService.save(annonce);
    }

    @Operation(summary = "Mettre à jour une annonce")
    @PutMapping("/{id}")
    public ResponseEntity<Annonces> update(@PathVariable Integer id, @RequestBody Annonces annonce) {
        if (annoncesService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        annonce.setIdAnnonce(id); // On s'assure de l'ID pour le champ idAnnonce
        return ResponseEntity.ok(annoncesService.save(annonce));
    }

    @Operation(summary = "Supprimer une annonce")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (annoncesService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        annoncesService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}