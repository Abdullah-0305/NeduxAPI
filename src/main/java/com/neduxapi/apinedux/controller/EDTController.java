package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.LessonResponseDTO;
import com.neduxapi.apinedux.entities.Cours;
import com.neduxapi.apinedux.repositories.CoursRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/edt")
@CrossOrigin("*")
@RequiredArgsConstructor
public class EDTController {

    private final CoursRepository coursRepository;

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

        // Liste des classes
        if (c.getClasse() != null) {
            dto.setIdClasses(List.of(c.getClasse().getIdClasse()));
        }

        return dto;
    }
}