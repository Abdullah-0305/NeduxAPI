package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.EtudiantDTO;
import com.neduxapi.apinedux.entities.*;
import com.neduxapi.apinedux.services.EtudiantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin("*")
@Tag(name = "Etudiant", description = "Gestion des étudiants")
@SecurityRequirement(name = "bearerAuth")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @Operation(summary = "Inscription d'un étudiant")
    @PostMapping("/register/{idEtablissement}")
    public ResponseEntity<?> register(@PathVariable Integer idEtablissement, @RequestBody EtudiantDTO dto) {
        try {
            Etudiant etu = new Etudiant();
            mapDtoToEntity(etu, dto);

            Etablissement etab = new Etablissement();
            etab.setIdEtablissement(idEtablissement);
            etu.setEtablissement(etab);

            return ResponseEntity.status(201).body(etudiantService.save(etu));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }

    @Operation(summary = "Mettre à jour un étudiant")
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody EtudiantDTO dto) {
        Etudiant existing = etudiantService.findById(id);
        if (existing == null) return ResponseEntity.notFound().build();

        // On reporte les modifs du DTO sur l'entité existante
        mapDtoToEntity(existing, dto);

        // Gestion mdp spécifique
        if (dto.getMotDePasse() != null && !dto.getMotDePasse().isBlank()) {
            existing.setMotDePasse(dto.getMotDePasse());
        }

        try {
            return ResponseEntity.ok(etudiantService.save(existing));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }

    @GetMapping
    public List<Etudiant> getAll() { return etudiantService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> getById(@PathVariable Integer id) {
        Etudiant e = etudiantService.findById(id);
        return e != null ? ResponseEntity.ok(e) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (etudiantService.findById(id) == null) return ResponseEntity.notFound().build();
        etudiantService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // --- LOGIQUE DE MAPPING ---
    private void mapDtoToEntity(Etudiant entity, EtudiantDTO dto) {
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setMail(dto.getMail());
        entity.setNomUtilisateur(dto.getNomUtilisateur() != null ? dto.getNomUtilisateur() : dto.getMail());
        entity.setAdresse(dto.getAdresse());
        entity.setTelephone(dto.getTelephone());
        entity.setNumeroEtudiant(dto.getNumeroEtudiant());

        if (dto.getIdClasse() != null) {
            Classe c = new Classe();
            c.setIdClasse(dto.getIdClasse());
            entity.setClasse(c);
        }
    }
}