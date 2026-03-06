package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.ClubResponseDTO;
import com.neduxapi.apinedux.entities.ClubAsso;
import com.neduxapi.apinedux.services.ClubAssoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clubs")
@CrossOrigin("*")
@Tag(name = "Club Asso")
@SecurityRequirement(name = "bearerAuth")
public class ClubAssoController {

    @Autowired
    private ClubAssoService clubAssoService;

    @Operation(summary = "1. Obtenir la liste des clubs selon l'idEtab")
    @GetMapping("/etablissement/{idEtab}")
    public List<ClubResponseDTO> getByEtab(@PathVariable Integer idEtab) {
        return clubAssoService.findByEtablissement(idEtab);
    }

    @Operation(summary = "Changer la visibilité d'un club via paramètre URL")
    @PatchMapping("/{id}/visibility")
    public ResponseEntity<ClubResponseDTO> changeVisibility(
            @PathVariable Integer id,
            @RequestParam boolean status) { // Récupère ?status=true
        return ResponseEntity.ok(clubAssoService.changeVisibility(id, status));
    }

    @Operation(summary = "3. Supprimer un club")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (clubAssoService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        clubAssoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Créer un club")
    @PostMapping
    public ClubAsso create(@RequestBody ClubAsso clubAsso) {
        return clubAssoService.save(clubAsso);
    }
}