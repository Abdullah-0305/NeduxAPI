package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.CoursNoteRequest;
import com.neduxapi.apinedux.dto.LessonResponseDTO;
import com.neduxapi.apinedux.entities.Cours;
import com.neduxapi.apinedux.repositories.CoursRepository;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/edt")
@CrossOrigin("*")
@RequiredArgsConstructor
public class EDTController {

    private final CoursRepository coursRepository;
    private final String uploadPath = "cours/";

    // --- 1. VUE PAR CLASSE ---

    @GetMapping("/classe/{nomClasse}/daily")
    public List<LessonResponseDTO> getDailyByClass(
            @PathVariable String nomClasse,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return coursRepository.findByClasse_NomClasseAndJourSemaine(nomClasse, date)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @GetMapping("/classe/{nomClasse}/weekly")
    public List<LessonResponseDTO> getWeeklyByClass(
            @PathVariable String nomClasse,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return coursRepository.findByClasse_NomClasseAndJourSemaineBetweenOrderByJourSemaineAscHeureDebutAsc(
                        nomClasse, date, date.plusDays(6))
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @GetMapping("/classe/{nomClasse}/monthly")
    public List<LessonResponseDTO> getMonthlyByClass(
            @PathVariable String nomClasse,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return coursRepository.findByClasse_NomClasseAndJourSemaineBetweenOrderByJourSemaineAscHeureDebutAsc(
                        nomClasse, date, date.withDayOfMonth(date.lengthOfMonth()))
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    // --- 2. VUE PAR ENSEIGNANT ---

    @GetMapping("/prof/{idProf}/daily")
    public List<LessonResponseDTO> getDailyByProf(@PathVariable Integer idProf, @RequestParam LocalDate date) {
        return coursRepository.findByProf_IdUtilisateurAndJourSemaine(idProf, date)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @GetMapping("/prof/{idProf}/weekly")
    public List<LessonResponseDTO> getWeeklyByProf(@PathVariable Integer idProf, @RequestParam LocalDate date) {
        return coursRepository.findByProf_IdUtilisateurAndJourSemaineBetweenOrderByJourSemaineAscHeureDebutAsc(
                        idProf, date, date.plusDays(6))
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @GetMapping("/prof/{idProf}/monthly")
    public List<LessonResponseDTO> getMonthlyByProf(@PathVariable Integer idProf, @RequestParam LocalDate date) {
        return coursRepository.findByProf_IdUtilisateurAndJourSemaineBetweenOrderByJourSemaineAscHeureDebutAsc(
                        idProf, date, date.withDayOfMonth(date.lengthOfMonth()))
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    // --- 3. VUE PAR SALLE ---

    @GetMapping("/salle/{idSalle}/weekly")
    public List<LessonResponseDTO> getWeeklyBySalle(@PathVariable Integer idSalle, @RequestParam LocalDate date) {
        return coursRepository.findBySalle_IdSalleAndJourSemaineBetweenOrderByJourSemaineAscHeureDebutAsc(
                        idSalle, date, date.plusDays(6))
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    // --- MÉTHODE DE CONVERSION ---
    private LessonResponseDTO convertToDTO(Cours c) {
        LessonResponseDTO dto = new LessonResponseDTO();

        dto.setIdCours(c.getIdCours());
        dto.setIdMatiere(c.getRessource() != null ? c.getRessource().getIdRessources() : 0);
        dto.setIdEnseignant(c.getProf() != null ? c.getProf().getIdUtilisateur() : 0);
        dto.setIdSalle(c.getSalle() != null ? c.getSalle().getIdSalle() : 0);

        dto.setMatiere(c.getRessource() != null ? c.getRessource().getTitre() : "Matière inconnue");
        dto.setEnseignant(c.getProf() != null ? (c.getProf().getNom() + " " + c.getProf().getPrenom()) : "Pas de prof");
        dto.setSalle(c.getSalle() != null ? c.getSalle().getNumeroSalle() : "S.A");

        dto.setDate(c.getJourSemaine().atStartOfDay());
        dto.setStartTime(c.getHeureDebut().toString());
        dto.setEndTime(c.getHeureFin().toString());

        dto.setNote(c.getNote());
        dto.setUrlFichier(c.getFichier());

        // RÉCUPÉRATION DES CLASSES (Gestion des cours partagés/Amphi)
        // On cherche tous les cours ayant lieu au même moment, même salle, même prof
        List<Cours> coursSimultanes = coursRepository.findSimultaneousCourses(
                c.getJourSemaine(),
                c.getHeureDebut(),
                c.getSalle().getIdSalle(),
                c.getProf().getIdUtilisateur()
        );

        dto.setIdClasses(coursSimultanes.stream()
                .map(j -> j.getClasse().getIdClasse())
                .distinct().collect(Collectors.toList()));

        dto.setClasses(coursSimultanes.stream()
                .map(j -> j.getClasse().getNomClasse())
                .distinct().collect(Collectors.toList()));

        return dto;
    }

    @Operation(summary = "Mettre à jour la note d'un cours (pour toutes les classes liées)")
    @PatchMapping("/{lessonId}/note")
    public ResponseEntity<?> updateLessonNote(
            @PathVariable Integer lessonId,
            @RequestBody CoursNoteRequest request) {
        try {
            // 1. Trouver le cours de référence
            Cours coursRef = coursRepository.findById(lessonId)
                    .orElseThrow(() -> new RuntimeException("Cours introuvable"));

            // 2. Trouver tous les cours qui ont lieu en même temps (Amphi/Partagé)
            List<Cours> tousLesCoursLies = coursRepository.findSimultaneousCourses(
                    coursRef.getJourSemaine(),
                    coursRef.getHeureDebut(),
                    coursRef.getSalle().getIdSalle(),
                    coursRef.getProf().getIdUtilisateur()
            );

            // 3. Mettre à jour la note pour chaque cours trouvé
            tousLesCoursLies.forEach(c -> c.setNote(request.note()));

            coursRepository.saveAll(tousLesCoursLies);

            return ResponseEntity.ok("Note mise à jour pour " + tousLesCoursLies.size() + " classe(s).");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }

    @Operation(summary = "Ajouter ou modifier le fichier d'un cours")
    @PatchMapping(value = "/{lessonId}/fichier", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateFichier(
            @PathVariable Integer lessonId,
            @RequestParam(value = "file", required = false) MultipartFile file) {
        try {
            Cours cours = coursRepository.findById(lessonId)
                    .orElseThrow(() -> new RuntimeException("Cours introuvable"));

            if (file == null || file.isEmpty()) {
                if (cours.getFichier() != null) {
                    Files.deleteIfExists(Paths.get(uploadPath + cours.getFichier()));
                    cours.setFichier(null);
                    coursRepository.save(cours);
                }
                return ResponseEntity.ok("Fichier supprimé avec succès.");
            }

            if (cours.getFichier() != null) {
                Files.deleteIfExists(Paths.get(uploadPath + cours.getFichier()));
            }

            String originalName = file.getOriginalFilename();
            String uniqueFileName = "COURS_" + lessonId + "_" + System.currentTimeMillis() + "_" + originalName;

            Path root = Paths.get(uploadPath);
            if (!Files.exists(root)) Files.createDirectories(root);
            Files.copy(file.getInputStream(), root.resolve(uniqueFileName), StandardCopyOption.REPLACE_EXISTING);

            cours.setFichier(uniqueFileName);
            coursRepository.save(cours);

            return ResponseEntity.ok("Fichier mis à jour : " + uniqueFileName);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de la gestion du fichier : " + e.getMessage());
        }
    }

    @Operation(summary = "Supprimer le fichier d'un cours")
    @DeleteMapping("/{lessonId}/fichier")
    public ResponseEntity<?> deleteFichier(@PathVariable Integer lessonId) {
        return updateFichier(lessonId, null);
    }
}