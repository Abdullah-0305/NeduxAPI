package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.DevoirRequestDTO;
import com.neduxapi.apinedux.dto.DevoirResponseDTO;
import com.neduxapi.apinedux.services.DevoirService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devoirs")
@CrossOrigin("*")
@RequiredArgsConstructor
public class DevoirController {

    private final DevoirService devoirService;

    @PostMapping
    public ResponseEntity<DevoirResponseDTO> create(@RequestBody DevoirRequestDTO dto) {
        return ResponseEntity.status(201).body(devoirService.save(dto));
    }

    // Récupérer les devoirs pour un prof spécifique
    @GetMapping("/prof/{idProf}")
    public List<DevoirResponseDTO> getByProf(@PathVariable Integer idProf) {
        return devoirService.findByProf(idProf);
    }

    // Récupérer les devoirs pour une classe spécifique et par matière
    @Operation(summary = "Récupérer les devoirs d'une classe (avec filtre matière optionnel)")
    @GetMapping("/classe/{idClasse}")
    public List<DevoirResponseDTO> getByClasse(
            @PathVariable Integer idClasse,
            @RequestParam(required = false) Integer idRessource) {

        return devoirService.findByClasse(idClasse, idRessource);
    }

    @Operation(summary = "Mettre à jour un devoir existant")
    @PutMapping("/{id}")
    public ResponseEntity<DevoirResponseDTO> update(@PathVariable Integer id, @RequestBody DevoirRequestDTO dto) {
        return ResponseEntity.ok(devoirService.update(id, dto));
    }

    @Operation(summary = "Supprimer un devoir")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        devoirService.delete(id);
        return ResponseEntity.noContent().build();
    }
}