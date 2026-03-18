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
    public List<LessonResponseDTO> getMonthlyByProf(
            @PathVariable Integer idProf,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        LocalDate start = date.withDayOfMonth(1);
        LocalDate end = date.withDayOfMonth(date.lengthOfMonth());

        return coursRepository.findByProf_IdUtilisateurAndJourSemaineBetweenOrderByJourSemaineAscHeureDebutAsc(
                        idProf, start, end)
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

        // IDs Techniques (Empêche le crash System.Int32 en C#)
        dto.setIdCours(c.getIdCours());
        dto.setIdMatiere(c.getRessource() != null ? c.getRessource().getIdRessources() : 0);
        dto.setIdEnseignant(c.getProf() != null ? c.getProf().getIdUtilisateur() : 0);
        dto.setIdSalle(c.getSalle() != null ? c.getSalle().getIdSalle() : 0);

        // Données d'affichage (Strings)
        dto.setMatiere(c.getRessource() != null ? c.getRessource().getTitre() : "Matière inconnue");
        dto.setEnseignant(c.getProf() != null ? (c.getProf().getNom() + " " + c.getProf().getPrenom()) : "Pas de prof");
        dto.setSalle(c.getSalle() != null ? c.getSalle().getNumeroSalle() : "S.A");

        // Formatage Temps/Date
        dto.setDate(c.getJourSemaine().atStartOfDay());
        dto.setStartTime(c.getHeureDebut().toString());
        dto.setEndTime(c.getHeureFin().toString());

        dto.setNote(c.getNote());
        dto.setUrlFichier(c.getFichier());

        // Liste des classes
        if (c.getClasse() != null) {
            dto.setIdClasses(List.of(c.getClasse().getIdClasse()));
        }

        return dto;
    }

    @Operation(summary = "Mettre à jour la note d'un cours")
    @PatchMapping("/{lessonId}/note")
    public ResponseEntity<?> updateLessonNote(
            @PathVariable Integer lessonId,
            @RequestBody CoursNoteRequest request) { // Utilisation du DTO ici
        try {
            Cours cours = coursRepository.findById(lessonId)
                    .orElseThrow(() -> new RuntimeException("Cours introuvable"));

            // On enregistre uniquement le contenu de la note
            cours.setNote(request.note());

            coursRepository.save(cours);
            return ResponseEntity.ok().build();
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

            // 1. Gérer la suppression si aucun fichier n'est envoyé
            if (file == null || file.isEmpty()) {
                if (cours.getFichier() != null) {
                    Files.deleteIfExists(Paths.get(uploadPath + cours.getFichier()));
                    cours.setFichier(null);
                    coursRepository.save(cours);
                }
                return ResponseEntity.ok("Fichier supprimé avec succès.");
            }

            // 2. Supprimer l'ancien fichier physique s'il existe
            if (cours.getFichier() != null) {
                Files.deleteIfExists(Paths.get(uploadPath + cours.getFichier()));
            }

            // 3. Générer un nom unique : ID_COURS + TIMESTAMP + NOM_ORIGINAL
            String originalName = file.getOriginalFilename();
            String uniqueFileName = "COURS_" + lessonId + "_" + System.currentTimeMillis() + "_" + originalName;

            // 4. Sauvegarde physique
            Path root = Paths.get(uploadPath);
            if (!Files.exists(root)) Files.createDirectories(root);
            Files.copy(file.getInputStream(), root.resolve(uniqueFileName), StandardCopyOption.REPLACE_EXISTING);

            // 5. Mise à jour en base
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