package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.ClubResponseDTO;
import com.neduxapi.apinedux.entities.ClubAsso;
import com.neduxapi.apinedux.entities.Etablissement;
import com.neduxapi.apinedux.services.ClubAssoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clubs")
@CrossOrigin("*")
@Tag(name = "Club Asso")
@SecurityRequirement(name = "bearerAuth")
public class ClubAssoController {

    @Autowired
    private ClubAssoService clubAssoService;

    @Operation(summary = "Obtenir les clubs d'un établissement par statut (APPROVED, PENDING, REJECTED)")
    @GetMapping("/etablissement/{idEtab}/filter")
    public List<ClubResponseDTO> getByEtabAndStatus(
            @PathVariable Integer idEtab,
            @RequestParam String status) { // Exemple: /filter?status=PENDING
        return clubAssoService.findByEtablissementAndStatus(idEtab, status);
    }

    @Operation(summary = "Obtenir TOUS les clubs d'un établissement (Admin/Debug)")
    @GetMapping("/etablissement/{idEtab}/all")
    public List<ClubResponseDTO> getAllByEtab(@PathVariable Integer idEtab) {
        // Utilise la méthode findByEtablissement classique qui ne filtre pas sur le status
        return clubAssoService.findByEtablissement(idEtab);
    }

    @Operation(summary = "2. Créer un nouveau club pour un établissement")
    @PostMapping("/{idEtab}")
    public ResponseEntity<ClubResponseDTO> create(
            @PathVariable Integer idEtab,
            @RequestBody ClubAsso club) {

        Etablissement etab = new Etablissement();
        etab.setIdEtablissement(idEtab);
        club.setEtablissement(etab);

        // Par défaut à la création, on force le statut PENDING
        club.setApprovalStatus("PENDING");

        ClubAsso saved = clubAssoService.save(club);
        // On repasse par le service pour renvoyer le DTO mappé (icônes, gradients, etc.)
        return ResponseEntity.status(201).body(clubAssoService.mapToDTO(saved));
    }

    @Operation(summary = "3. Changer la visibilité d'un club")
    @PatchMapping("/{id}/visibility")
    public ResponseEntity<ClubResponseDTO> changeVisibility(
            @PathVariable Integer id,
            @RequestParam boolean status) {
        return ResponseEntity.ok(clubAssoService.changeVisibility(id, status));
    }

    @Operation(summary = "4. Approuver ou Refuser un club (Admin)")
    @PatchMapping("/{id}/approval")
    public ResponseEntity<ClubResponseDTO> updateApproval(
            @PathVariable Integer id,
            @RequestBody Map<String, String> payload) {

        String status = payload.get("status"); // APPROVED ou REJECTED
        String reason = payload.get("reason"); // On utilise 'reason' pour le motif du refus

        return ResponseEntity.ok(clubAssoService.updateApproval(id, status, reason));
    }

    @Operation(summary = "5. Supprimer un club")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (clubAssoService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        clubAssoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}