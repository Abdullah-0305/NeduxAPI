package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.ClubProposalDTO;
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

    @Operation(summary = "Créer un nouveau club avec un responsable (ID Étudiant)")
    @PostMapping("/{idEtab}")
    public ResponseEntity<ClubResponseDTO> create(
            @PathVariable Integer idEtab,
            @RequestParam Integer idResponsable, // On passe l'ID de l'étudiant ici
            @RequestBody ClubAsso club) {

        Etablissement etab = new Etablissement();
        etab.setIdEtablissement(idEtab);
        club.setEtablissement(etab);
        club.setApprovalStatus("PENDING");

        return ResponseEntity.status(201).body(clubAssoService.saveWithResponsable(club, idResponsable));
    }

    @GetMapping("/etablissement/{idEtab}/filter")
    public List<ClubResponseDTO> getByEtabAndStatus(@PathVariable Integer idEtab, @RequestParam String status) {
        return clubAssoService.findByEtablissementAndStatus(idEtab, status);
    }

    @GetMapping("/etablissement/{idEtab}/all")
    public List<ClubResponseDTO> getAllByEtab(@PathVariable Integer idEtab) {
        return clubAssoService.findByEtablissement(idEtab);
    }

    @PatchMapping("/{id}/visibility")
    public ResponseEntity<ClubResponseDTO> changeVisibility(@PathVariable Integer id, @RequestParam boolean status) {
        return ResponseEntity.ok(clubAssoService.changeVisibility(id, status));
    }

    @PatchMapping("/{id}/approval")
    public ResponseEntity<ClubResponseDTO> updateApproval(@PathVariable Integer id, @RequestBody Map<String, String> payload) {
        String status = payload.get("status");
        String reason = payload.get("reason");
        return ResponseEntity.ok(clubAssoService.updateApproval(id, status, reason));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (clubAssoService.findById(id) == null) return ResponseEntity.notFound().build();
        clubAssoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Récupérer mes demandes de création de club")
    @GetMapping("/proposals/my-proposals")
    public ResponseEntity<List<ClubProposalDTO>> getMyProposals(@RequestParam Integer idUser) {
        return ResponseEntity.ok(clubAssoService.getMyProposals(idUser));
    }

    @Operation(summary = "Annuaire des clubs avec filtre (my-clubs ou discover)")
    @GetMapping("/etudiant/annuaire")
    public ResponseEntity<List<ClubResponseDTO>> getAnnuaire(
            @RequestParam Integer idLogue,
            @RequestParam Integer idEtab,
            @RequestParam(required = false) String filter) {
        return ResponseEntity.ok(clubAssoService.getClubsByFilter(idLogue, idEtab, filter));
    }

    @Operation(summary = "Détails complets d'un club")
    @GetMapping("/{idClub}/dashboard")
    public ResponseEntity<ClubResponseDTO> getClubDashboard(@PathVariable Integer idClub) {
        ClubAsso club = clubAssoService.findById(idClub);
        if (club == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(clubAssoService.mapToDTO(club));
    }

    @Operation(summary = "Mise à jour des infos du club par le responsable (Description, Horaire, Lieu)")
    @PutMapping("/{idClub}/details")
    public ResponseEntity<ClubResponseDTO> updateDetails(
            @PathVariable Integer idClub,
            @RequestParam Integer idUser, // L'ID de celui qui tente de modifier
            @RequestBody ClubAsso clubDetails) {

        try {
            ClubResponseDTO updated = clubAssoService.updateClubDetails(idClub, idUser, clubDetails);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            // Renvoie une 403 Forbidden si ce n'est pas le bon responsable
            return ResponseEntity.status(403).build();
        }
    }
}