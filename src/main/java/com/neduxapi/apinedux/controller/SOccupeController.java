package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.SOccupe;
import com.neduxapi.apinedux.services.SOccupeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/occupations") // Pluriel standard
@CrossOrigin("*")
@Tag(name = "Suivi Actions Admin (SOccupe)", description = "Historique des actions des administrateurs sur les filières")
@SecurityRequirement(name = "bearerAuth")
public class SOccupeController {

    @Autowired
    private SOccupeService sOccupeService;

    @Operation(summary = "Récupérer tout l'historique des occupations")
    @GetMapping
    public List<SOccupe> getAll() {
        return sOccupeService.findAll();
    }

    @Operation(summary = "Récupérer une action de suivi par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<SOccupe> getById(@PathVariable Integer id) {
        SOccupe occupation = sOccupeService.findById(id);
        return occupation != null ? ResponseEntity.ok(occupation) : ResponseEntity.notFound().build();
    }

    // --- ENDPOINTS DE TRAÇABILITÉ ---

    @Operation(summary = "Lister les actions d'un administrateur spécifique")
    @GetMapping("/admin/{idAdmin}")
    public List<SOccupe> getByAdmin(@PathVariable Integer idAdmin) {
        // Appelle repository.findByAdmin_IdUtilisateur(idAdmin)
        return sOccupeService.findByAdmin(idAdmin);
    }

    @Operation(summary = "Lister l'historique des changements d'une filière")
    @GetMapping("/filiere/{idFiliere}")
    public List<SOccupe> getByFiliere(@PathVariable Integer idFiliere) {
        // Appelle repository.findByFiliere_IdFiliere(idFiliere)
        return sOccupeService.findByFiliere(idFiliere);
    }

    // --------------------------------

    @Operation(summary = "Enregistrer une nouvelle action d'administration")
    @ApiResponse(responseCode = "201", description = "Action enregistrée dans l'historique")
    @PostMapping
    public ResponseEntity<SOccupe> create(@RequestBody SOccupe occupation) {
        // La date d'action peut être forcée ici si elle n'est pas envoyée
        return ResponseEntity.status(201).body(sOccupeService.save(occupation));
    }

    @Operation(summary = "Supprimer une entrée de l'historique")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (sOccupeService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        sOccupeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}