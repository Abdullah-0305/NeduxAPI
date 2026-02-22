package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.EtudiantDTO;
import com.neduxapi.apinedux.entities.Classe;
import com.neduxapi.apinedux.entities.Etablissement;
import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.services.EtudiantService;
import com.neduxapi.apinedux.services.UtilisateurService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin("*")
@Tag(name = "Etudiant", description = "Gestion des étudiants et de leurs affectations")
@SecurityRequirement(name = "bearerAuth")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @Autowired
    private UtilisateurService utilisateurService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Operation(summary = "Inscription simplifiée d'un étudiant")
    @PostMapping("/register/{idEtablissement}")
    public ResponseEntity<?> register(
            @PathVariable Integer idEtablissement,
            @RequestBody EtudiantDTO dto) {

        try {
            // 1. Création de l'objet Etudiant réel
            Etudiant etudiant = new Etudiant();
            etudiant.setNom(dto.getNom());
            etudiant.setPrenom(dto.getPrenom());
            etudiant.setMail(dto.getMail());
            etudiant.setNomUtilisateur(dto.getNomUtilisateur());
            etudiant.setAdresse(dto.getAdresse());
            etudiant.setTelephone(dto.getTelephone());

            // 2. Hashage du mot de passe
            etudiant.setMotDePasse(passwordEncoder.encode(dto.getMotDePasse()));

            // 3. Liaison avec l'établissement et la classe (via IDs)
            // On crée des objets "proxies" avec juste l'ID pour JPA
            Etablissement etab = new Etablissement();
            etab.setIdEtablissement(idEtablissement);
            etudiant.setEtablissement(etab);

            if (dto.getIdClasse() != null) {
                Classe classe = new Classe();
                classe.setIdClasse(dto.getIdClasse());
                etudiant.setClasse(classe);
            }

            // 4. Sauvegarde
            Etudiant saved = etudiantService.save(etudiant);
            return ResponseEntity.status(201).body("Étudiant inscrit avec succès !");

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }

    @Operation(summary = "Récupérer tous les étudiants")
    @GetMapping
    public List<Etudiant> getAll() {
        return etudiantService.findAll();
    }

    @Operation(summary = "Récupérer un étudiant par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> getById(@PathVariable Integer id) {
        Etudiant etudiant = etudiantService.findById(id);
        return etudiant != null ? ResponseEntity.ok(etudiant) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Rechercher par établissement")
    @GetMapping("/etablissement/{idEtablissement}")
    public ResponseEntity<List<Etudiant>> getByEtablissement(@PathVariable Integer idEtablissement) {
        List<Etudiant> etudiants = etudiantService.findByEtablissement(idEtablissement);
        return ResponseEntity.ok(etudiants);
    }

    @Operation(summary = "Lister les étudiants d'une classe")
    @GetMapping("/classe/{idClasse}/etablissement/{idEtablissement}")
    public List<Etudiant> getByClasse(@PathVariable Integer idClasse, @PathVariable Integer idEtablissement) {
        return etudiantService.findByClasseAndEtablissement(idClasse, idEtablissement);
    }

    @Operation(summary = "Mettre à jour un étudiant")
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody Etudiant updatedData) {
        Etudiant existingEtudiant = etudiantService.findById(id);

        if (existingEtudiant == null) {
            return ResponseEntity.notFound().build();
        }

        // On met à jour uniquement les champs autorisés
        existingEtudiant.setNom(updatedData.getNom());
        existingEtudiant.setPrenom(updatedData.getPrenom());
        existingEtudiant.setMail(updatedData.getMail());
        existingEtudiant.setAdresse(updatedData.getAdresse());
        existingEtudiant.setTelephone(updatedData.getTelephone());
        existingEtudiant.setNumeroEtudiant(updatedData.getNumeroEtudiant());

        // Pour la classe, on vérifie si elle est fournie
        if (updatedData.getClasse() != null) {
            existingEtudiant.setClasse(updatedData.getClasse());
        }

        // On sauvegarde l'objet qu'on a récupéré et modifié
        return ResponseEntity.ok(etudiantService.save(existingEtudiant));
    }

    @Operation(summary = "Supprimer un étudiant")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (etudiantService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        etudiantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}