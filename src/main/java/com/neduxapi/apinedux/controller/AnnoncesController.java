package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.AnnonceRequestDTO;
import com.neduxapi.apinedux.dto.AnnonceResponseDTO;
import com.neduxapi.apinedux.entities.Annonces;
import com.neduxapi.apinedux.services.AnnoncesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

    // Route Desktop : s'adapte si c'est un Prof ou un Admin qui appelle
    @GetMapping("/desktop")
    public ResponseEntity<List<AnnonceResponseDTO>> getForDesktop(
            @RequestParam Integer userId,
            @RequestParam String role,
            @RequestParam Integer idEtab) {
        return ResponseEntity.ok(annoncesService.listerPourDesktop(userId, role, idEtab));
    }

    @GetMapping("/mobile")
    public ResponseEntity<List<AnnonceResponseDTO>> getForMobile(
            @RequestParam String classeId,
            @RequestParam Integer idEtab) {
        return ResponseEntity.ok(annoncesService.listerPourEtudiant(classeId, idEtab));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnnonceResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(annoncesService.findById(id));
    }

    @PostMapping("/create")
    public ResponseEntity<AnnonceResponseDTO> create(@RequestBody AnnonceRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(annoncesService.creerAnnonce(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        annoncesService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}