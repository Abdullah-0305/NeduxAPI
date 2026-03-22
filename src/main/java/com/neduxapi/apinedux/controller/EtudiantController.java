package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.DocumentDTO;
import com.neduxapi.apinedux.dto.EtudiantDTO;
import com.neduxapi.apinedux.entities.*;
import com.neduxapi.apinedux.repositories.DocumentEtudiantRepository;
import com.neduxapi.apinedux.services.EtudiantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin("*")
@Tag(name = "Etudiant", description = "Gestion des étudiants et de leurs documents")
@SecurityRequirement(name = "bearerAuth")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @Autowired
    private DocumentEtudiantRepository documentRepository; // Injection pour les fichiers

    private final String uploadPath = "etudiants/"; // Ton nouveau chemin

    // --- ENDPOINTS DOCUMENTS ---

    @Operation(summary = "Uploader un document pour un étudiant")
    @PostMapping(value = "/{id}/documents", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadDocument(
            @PathVariable Integer id,
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "type", defaultValue = "Divers") String type) {
        try {
            Etudiant etu = etudiantService.findById(id);
            if (etu == null) return ResponseEntity.notFound().build();

            // Création du dossier s'il n'existe pas
            Path root = Paths.get(uploadPath);
            if (!Files.exists(root)) Files.createDirectories(root);

            // Nom de fichier unique
            String fileName = "DOC_" + id + "_" + System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Files.copy(file.getInputStream(), root.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);

            // Enregistrement base
            DocumentEtudiant doc = new DocumentEtudiant();
            doc.setNomOriginal(file.getOriginalFilename());
            doc.setNomStockage(fileName);
            doc.setTypeDocument(type);
            doc.setDateDepot(LocalDateTime.now());
            doc.setEtudiant(etu);

            documentRepository.save(doc);
            return ResponseEntity.status(201).body("Fichier enregistré avec succès : " + fileName);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur upload : " + e.getMessage());
        }
    }

    @GetMapping("/{id}/documents")
    public ResponseEntity<List<DocumentDTO>> getDocuments(@PathVariable Integer id) {
        List<DocumentEtudiant> docs = documentRepository.findByEtudiant_IdUtilisateur(id);

        List<DocumentDTO> dtos = docs.stream().map(doc -> {
            DocumentDTO dto = new DocumentDTO();
            dto.setIdDocument(doc.getIdDocument());
            dto.setNomOriginal(doc.getNomOriginal());
            dto.setNomStockage(doc.getNomStockage());
            dto.setTypeDocument(doc.getTypeDocument());
            dto.setDateDepot(doc.getDateDepot().toString());
            return dto;
        }).toList();

        return ResponseEntity.ok(dtos);
    }

    @Operation(summary = "Supprimer un document")
    @DeleteMapping("/documents/{idDocument}")
    public ResponseEntity<?> deleteDocument(@PathVariable Integer idDocument) {
        return documentRepository.findById(idDocument).map(doc -> {
            try {
                Files.deleteIfExists(Paths.get(uploadPath + doc.getNomStockage()));
                documentRepository.delete(doc);
                return ResponseEntity.noContent().build();
            } catch (IOException e) {
                return ResponseEntity.internalServerError().build();
            }
        }).orElse(ResponseEntity.notFound().build());
    }

    // --- ENDPOINTS ETUDIANTS (Existants) ---

    @Operation(summary = "Inscription d'un étudiant")
    @PostMapping("/register/{idEtablissement}")
    public ResponseEntity<?> register(@PathVariable Integer idEtablissement, @RequestBody EtudiantDTO dto) {
        try {
            Etudiant etu = new Etudiant();
            mapDtoToEntity(etu, dto);

            // Mot de passe initial
            etu.setMotDePasse(dto.getMotDePasse());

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

        mapDtoToEntity(existing, dto);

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