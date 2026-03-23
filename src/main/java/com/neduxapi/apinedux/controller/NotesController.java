package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.ControleItemDTO;
import com.neduxapi.apinedux.dto.NoteItemDTO;
import com.neduxapi.apinedux.dto.StudentSubjectGradesDTO;
import com.neduxapi.apinedux.services.NotesService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
@CrossOrigin("*")
public class NotesController {

    private final NotesService notesService;

    @Operation(summary = "Récupérer tous les contrôles d'un professeur")
    @GetMapping("/prof/{idProf}")
    public ResponseEntity<List<ControleItemDTO>> getControles(@PathVariable Integer idProf) {
        return ResponseEntity.ok(notesService.getControles(idProf));
    }

    @Operation(summary = "Filtrer les contrôles par ressource")
    @GetMapping("/ressource/{idRessource}")
    public ResponseEntity<List<ControleItemDTO>> getByRessource(@PathVariable Integer idRessource) {
        return ResponseEntity.ok(notesService.getControlesByRessource(idRessource));
    }

    @Operation(summary = "Créer un nouveau contrôle (génère auto les lignes de notes vides)")
    @PostMapping("/controle")
    public ResponseEntity<ControleItemDTO> addControle(@RequestBody ControleItemDTO dto) {
        return ResponseEntity.status(201).body(notesService.addControle(dto));
    }

    @Operation(summary = "Modifier l'en-tête d'un contrôle (titre, coef, date)")
    @PutMapping("/controle")
    public ResponseEntity<Void> updateControle(@RequestBody ControleItemDTO dto) {
        notesService.updateControle(dto);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Supprimer un contrôle et toutes les notes associées")
    @DeleteMapping("/controle/{id}")
    public ResponseEntity<Void> deleteControle(@PathVariable Integer id) {
        notesService.deleteControle(id);
        return ResponseEntity.noContent().build();
    }

    // --- Gestion des Notes ---

    @Operation(summary = "Sauvegarder les notes saisies pour un contrôle spécifique")
    @PostMapping("/controle/{idControle}/save-notes")
    public ResponseEntity<Void> saveNotes(
            @PathVariable Integer idControle,
            @RequestBody List<NoteItemDTO> notes) {
        try {
            notesService.saveNotes(idControle, notes);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/student/{idEtudiant}/releve")
    public ResponseEntity<List<StudentSubjectGradesDTO>> getStudentReleve(@PathVariable Integer idEtudiant) {
        return ResponseEntity.ok(notesService.getGradesForStudent(idEtudiant));
    }
}