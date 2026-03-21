package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.RetardRequestDTO;
import com.neduxapi.apinedux.dto.RetardResponseDTO;
import com.neduxapi.apinedux.services.RetardService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/retards")
@CrossOrigin("*")
public class RetardController {

    @Autowired
    private RetardService retardService;

    @GetMapping("/etudiant/{idEtudiant}")
    public List<RetardResponseDTO> getByEtudiant(@PathVariable Integer idEtudiant) {
        return retardService.listerParEtudiant(idEtudiant);
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<?> updateStatut(@PathVariable Integer id, @RequestBody String nouveauStatut) {
        try {
            return ResponseEntity.ok(retardService.updateStatut(id, nouveauStatut));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @Operation(
            summary = "Enregistrer un retard (WPF)",
            description = "Crée un nouveau retard. **Valeurs acceptées pour le statut :** 'Non justifiée', 'Justifiée', 'En attente'."
    )
    @PostMapping
    public ResponseEntity<?> create(@RequestBody RetardRequestDTO dto) {
        try {
            return ResponseEntity.status(201).body(retardService.saveFromDTO(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }

    @Operation(summary = "Lister tous les retards d'un établissement (WPF Admin)")
    @GetMapping("/etablissement/{idEtab}")
    public List<RetardResponseDTO> getByEtab(@PathVariable Integer idEtab) {
        return retardService.listerRetardsEtab(idEtab);
    }

    @Operation(summary = "Lister les retards filtrés par classe (WPF Admin)")
    @GetMapping("/classe/{idClasse}/etablissement/{idEtab}")
    public List<RetardResponseDTO> getByClasseAndEtab(
            @PathVariable Integer idClasse,
            @PathVariable Integer idEtab) {
        return retardService.listerRetardsParClasse(idClasse, idEtab);
    }
}
