package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.LessonRequestDTO;
import com.neduxapi.apinedux.entities.Cours;
import com.neduxapi.apinedux.repositories.CoursRepository;
import com.neduxapi.apinedux.services.CoursService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/cours") // Le nom est déjà au pluriel, c'est parfait
@CrossOrigin("*")
@Tag(name = "Cours", description = "Gestion des séances de cours et de l'emploi du temps")
@SecurityRequirement(name = "bearerAuth")
public class CoursController {

    @Autowired
    private CoursService coursService;

    @Autowired
    private CoursRepository coursRepository;

    @Operation(summary = "Récupérer tous les cours")
    @GetMapping
    public List<Cours> getAll() {
        return coursService.findAll();
    }

    @Operation(summary = "Récupérer un cours par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Cours> getById(@PathVariable Integer id) {
        Cours cours = coursService.findById(id);
        return cours != null ? ResponseEntity.ok(cours) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Mettre à jour un cours existant")
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody LessonRequestDTO dto) {
        try {
            // On s'assure que l'ID du DTO correspond à l'ID de l'URL
            dto.setIdCours(id);

            // Le service va gérer la mise à jour des relations par ID
            coursService.saveOrUpdate(dto);

            return ResponseEntity.ok("Cours mis à jour avec succès.");
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de la mise à jour : " + e.getMessage());
        }
    }

    @Operation(summary = "Ajouter ou modifier un cours (gère plusieurs classes)")
    @PostMapping
    public ResponseEntity<?> save(@RequestBody LessonRequestDTO dto) {
        try {
            // On appelle le service qui va boucler sur les IDs de classes
            coursService.saveOrUpdate(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body("Cours enregistré pour " + dto.getIdClasses().size() + " classes.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }

    @Operation(summary = "Supprimer un cours")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        coursService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Purger les cours d'une classe sur une période donnée")
    @DeleteMapping("/classe/{nomClasse}/range")
    public ResponseEntity<?> clearLessons(
            @PathVariable String nomClasse,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        try {
            coursRepository.deleteAssiduitasByPeriod(nomClasse, start, end);
            coursRepository.deleteByClasseAndPeriod(nomClasse, start, end);
            return ResponseEntity.ok("Emploi du temps purgé pour la classe " + nomClasse);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de la purge : " + e.getMessage());
        }
    }
}