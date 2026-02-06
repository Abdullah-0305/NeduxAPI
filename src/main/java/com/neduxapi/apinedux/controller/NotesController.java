package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Notes;
import com.neduxapi.apinedux.services.NotesService; // Assure-toi d'avoir ce service
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin("*")
@Tag(name = "Notes", description = "Gestion des relevés de notes")
@SecurityRequirement(name = "bearerAuth")
public class NotesController {

    @Autowired
    private NotesService noteService; // On utilise bien le service des notes !

    @Operation(summary = "Récupérer toutes les notes")
    @GetMapping
    public List<Notes> getAll() {
        return noteService.findAll();
    }

    @Operation(summary = "Récupérer une note par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Notes> getById(@PathVariable Integer id) {
        Notes note = noteService.findById(id);
        return note != null ? ResponseEntity.ok(note) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Lister les notes d'un étudiant")
    @GetMapping("/etudiant/{idEtudiant}")
    public List<Notes> getByEtudiant(@PathVariable Integer idEtudiant) {
        return noteService.findByEtudiant(idEtudiant);
    }

    @Operation(summary = "Créer une nouvelle note")
    @ApiResponse(responseCode = "201", description = "Note enregistrée avec succès")
    @PostMapping
    public ResponseEntity<Notes> create(@RequestBody Notes note) {
        return ResponseEntity.status(201).body(noteService.save(note));
    }

    @Operation(summary = "Mettre à jour une note")
    @PutMapping("/{id}")
    public ResponseEntity<Notes> update(@PathVariable Integer id, @RequestBody Notes note) {
        if (noteService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        note.setIdNote(id); // Remplace par le nom exact de ton champ ID (ex: idNote)
        return ResponseEntity.ok(noteService.save(note));
    }

    @Operation(summary = "Supprimer une note")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (noteService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        noteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}