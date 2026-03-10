package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.SchoolEventDTO;
import com.neduxapi.apinedux.entities.Etablissement;
import com.neduxapi.apinedux.entities.Evenement;
import com.neduxapi.apinedux.repositories.EtablissementRepository;
import com.neduxapi.apinedux.repositories.EvenementRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/evenements")
@CrossOrigin("*")
@RequiredArgsConstructor
@Tag(name = "Evénements", description = "Calendrier scolaire (Vacances, Examens...)")
public class EvenementController {

    private final EvenementRepository evenementRepository;

    private final EtablissementRepository etablissementRepository;

    @Operation(summary = "Récupérer tous les événements (Vue Prof/Admin)")
    @GetMapping
    public List<SchoolEventDTO> getAll() {
        return evenementRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @GetMapping("/etablissement/{idEtab}")
    public List<SchoolEventDTO> getByEtab(@PathVariable Integer idEtab) {
        return evenementRepository.findByEtablissement_IdEtablissement(idEtab)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Operation(summary = "Ajouter un événement (Admin uniquement)")
    @PostMapping
    public ResponseEntity<?> create(@RequestBody SchoolEventDTO dto) {
        try {
            Evenement e = new Evenement();
            e.setTitre(dto.getTitle());
            e.setTypeEvenement(dto.getEventType());
            e.setDateDebut(dto.getStartDate());
            e.setDateFin(dto.getEndDate());

            // Liaison avec l'établissement
            if (dto.getEtablissementId() != null) {
                Etablissement etab = etablissementRepository.findById(dto.getEtablissementId())
                        .orElseThrow(() -> new RuntimeException("Etablissement introuvable"));
                e.setEtablissement(etab);
            }

            evenementRepository.save(e);
            return ResponseEntity.ok("Événement lié à l'établissement " + dto.getEtablissementId());
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body("Erreur : " + ex.getMessage());
        }
    }

    @Operation(summary = "Supprimer un événement")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        evenementRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private SchoolEventDTO convertToDTO(Evenement e) {
        SchoolEventDTO dto = new SchoolEventDTO();
        dto.setId(e.getIdEvenement());
        dto.setTitle(e.getTitre());
        dto.setEventType(e.getTypeEvenement());
        dto.setStartDate(e.getDateDebut());
        dto.setEndDate(e.getDateFin());
        return dto;
    }
}