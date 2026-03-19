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

    @Operation(summary = "Mettre à jour un cours (affecte toutes les classes du créneau)")
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody LessonRequestDTO dto) {
        try {
            Cours coursRef = coursService.findById(id);
            if (coursRef == null) return ResponseEntity.notFound().build();

            // 1. Trouver les cours qui étaient liés AVANT la modification
            List<Cours> anciensCoursLies = coursRepository.findSimultaneousCourses(
                    coursRef.getJourSemaine(),
                    coursRef.getHeureDebut(),
                    coursRef.getSalle().getIdSalle(),
                    coursRef.getProf().getIdUtilisateur()
            );

            // 2. Mettre à jour chaque cours du groupe avec les nouvelles infos du DTO
            // On boucle sur les anciens cours pour leur appliquer les nouvelles valeurs (Heure, Salle, Ressource)
            for (Cours c : anciensCoursLies) {
                dto.setIdCours(c.getIdCours());
                // On s'assure de garder l'ID de la classe propre à chaque ligne
                dto.setIdClasses(List.of(c.getClasse().getIdClasse()));
                coursService.saveOrUpdate(dto);
            }

            return ResponseEntity.ok("Le créneau a été mis à jour pour toutes les classes concernées.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de la mise à jour groupée : " + e.getMessage());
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

    @Operation(summary = "Supprimer un cours (et ses occurrences simultanées pour les autres classes)")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Cours coursRef = coursService.findById(id);
        if (coursRef == null) return ResponseEntity.notFound().build();

        // 1. Trouver tous les cours jumeaux (même prof, heure, salle)
        List<Cours> coursLies = coursRepository.findSimultaneousCourses(
                coursRef.getJourSemaine(),
                coursRef.getHeureDebut(),
                coursRef.getSalle().getIdSalle(),
                coursRef.getProf().getIdUtilisateur()
        );

        // 2. Supprimer chaque occurrence
        for (Cours c : coursLies) {
            coursService.delete(c.getIdCours());
        }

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