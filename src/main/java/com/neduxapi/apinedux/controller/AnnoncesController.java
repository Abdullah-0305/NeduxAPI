package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.AnnonceDTO;
import com.neduxapi.apinedux.services.AnnoncesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/annonces")
@RequiredArgsConstructor
@Tag(name = "Annonces", description = "Système de fil d'actualité et notifications (Annonces ciblées)")
public class AnnoncesController {

    private final AnnoncesService annonceService;

    @Operation(
            summary = "Récupérer le fil d'actualité d'un utilisateur",
            description = "Récupère les annonces destinées au rôle de l'utilisateur (Tout le monde, Professeurs, Élèves) et calcule le statut 'lu/non lu'."
    )
    @GetMapping("/user/{idUser}")
    public ResponseEntity<List<AnnonceDTO>> getAllForUser(
            @Parameter(description = "ID de l'utilisateur connecté") @PathVariable Integer idUser) {
        return ResponseEntity.ok(annonceService.getAnnoncesForUser(idUser));
    }

    @Operation(
            summary = "Marquer une annonce comme lue",
            description = "Crée une entrée dans la table des lectures pour que l'annonce n'apparaisse plus comme 'nouvelle' (bordure bleue dans WPF)."
    )
    @ApiResponse(responseCode = "200", description = "Statut mis à jour avec succès")
    @PostMapping("/{idAnnonce}/read/{idUser}")
    public ResponseEntity<Void> markAsRead(
            @PathVariable Integer idAnnonce,
            @PathVariable Integer idUser) {
        annonceService.markAsRead(idAnnonce, idUser);
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = "Marquer une annonce comme lue",
            description = "Crée une entrée dans la table des lectures pour que l'annonce n'apparaisse plus comme 'nouvelle' (bordure bleue dans WPF)."
    )
    @ApiResponse(responseCode = "200", description = "Statut mis à jour avec succès")
    @DeleteMapping("/{idAnnonce}/unread/{idUser}")
    public ResponseEntity<Void> unmarkAsRead(
            @PathVariable Integer idAnnonce,
            @PathVariable Integer idUser) {
        annonceService.unmarkAsRead(idAnnonce, idUser);
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = "Publier une nouvelle annonce (Admin/Prof uniquement)",
            description = "Permet de diffuser un message. Le champ 'targetAudience' doit être : 'Tout le monde', 'Professeurs' ou 'Élèves'."
    )
    @PostMapping("/send/{idExp}")
    public ResponseEntity<?> send(
            @Parameter(description = "ID de l'expéditeur (doit être Admin ou Prof)") @PathVariable Integer idExp,
            @RequestBody AnnonceDTO dto) {
        annonceService.createAnnonce(dto, idExp);
        return ResponseEntity.status(201).body("Annonce publiée avec succès");
    }
}