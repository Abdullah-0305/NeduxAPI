package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.AnnouncementDTO;
import com.neduxapi.apinedux.services.AnnouncementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/clubs/{idClub}/announcements")
@Tag(name = "Club Announcements")
public class AnnouncementController {

    @Autowired
    private AnnouncementService announcementService;

    @Operation(summary = "Publier une annonce sur le mur du club (Texte + Fichier)")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AnnouncementDTO> postAnnouncement(
            @PathVariable Integer idClub,
            @RequestParam Integer idUser, // ID du responsable/admin qui publie
            @RequestPart("content") String content,
            @RequestPart(value = "file", required = false) MultipartFile file) {

        return ResponseEntity.status(201).body(announcementService.createAnnouncement(idClub, idUser, content, file));
    }

    @GetMapping
    public ResponseEntity<List<AnnouncementDTO>> getAnnouncements(@PathVariable Integer idClub) {
        // Liste des annonces triées par date décroissante
        return ResponseEntity.ok(announcementService.findByClub(idClub));
    }

    @Operation(summary = "Supprimer une annonce et son fichier joint")
    @DeleteMapping("/{idAnnouncement}")
    public ResponseEntity<Void> delete(@PathVariable Integer idAnnouncement, @RequestParam Integer idUser) {
        // Optionnel : Tu pourrais vérifier ici si idUser est bien l'auteur
        // ou le responsable du club avant de supprimer.

        announcementService.deleteAnnouncement(idAnnouncement);
        return ResponseEntity.noContent().build();
    }
}