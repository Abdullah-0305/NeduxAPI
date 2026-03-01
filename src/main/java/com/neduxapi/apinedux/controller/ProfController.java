package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.ProfDTO;
import com.neduxapi.apinedux.dto.ProfResponseDTO;
import com.neduxapi.apinedux.entities.Etablissement;
import com.neduxapi.apinedux.entities.Prof;
import com.neduxapi.apinedux.services.ProfService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profs")
@CrossOrigin("*")
@Tag(name = "Prof", description = "Gestion des professeurs et de leurs spécialités")
@SecurityRequirement(name = "bearerAuth")
public class ProfController {

    @Autowired
    private ProfService profService;

    @Operation(summary = "Récupérer tous les professeurs")
    @GetMapping
    public List<ProfResponseDTO> getAll() {
        return profService.findAllDTO();
    }

    @Operation(summary = "Récupérer un professeur par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<ProfResponseDTO> getById(@PathVariable Integer id) {
        ProfResponseDTO dto = profService.findByIdDTO(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Mettre à jour un prof", description = "Met à jour les informations d'un prof existant.")
    @ApiResponse(responseCode = "200", description = "Prof mis à jour avec succès")
    @ApiResponse(responseCode = "404", description = "Prof non trouvé")
    @PutMapping("/{id}")
    public ResponseEntity<Prof> update(@PathVariable Integer id, @RequestBody Prof prof) {
        Prof existingProf = profService.findById(id);
        if (existingProf == null) {
            return ResponseEntity.notFound().build();
        }
        prof.setIdUtilisateur(id);
        // On passe null ou une liste d'IDs si tu souhaites aussi mettre à jour les ressources ici
        return ResponseEntity.ok(profService.save(prof, null));
    }

    @Operation(summary = "Supprimer un prof")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (profService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        profService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Inscription d'un professeur avec affectation de ressources")
    @PostMapping("/register/{idEtablissement}")
    public ResponseEntity<?> register(
            @PathVariable Integer idEtablissement,
            @RequestBody ProfDTO dto) {

        try {
            // 1. Création et mapping de l'objet Prof
            Prof prof = new Prof();
            prof.setNom(dto.getNom());
            prof.setPrenom(dto.getPrenom());
            prof.setMail(dto.getMail());
            prof.setNomUtilisateur(dto.getMail());
            prof.setMotDePasse(dto.getMotDePasse()); // Sera haché dans le service
            prof.setAdresse(dto.getAdresse());
            prof.setTelephone(dto.getTelephone());
            prof.setSpecialite(dto.getSpecialite());

            // 2. Liaison établissement
            Etablissement etab = new Etablissement();
            etab.setIdEtablissement(idEtablissement);
            prof.setEtablissement(etab);

            // 3. Sauvegarde via le service
            Prof saved = profService.save(prof, dto.getIdsRessources());

            return ResponseEntity.status(HttpStatus.CREATED).body("Professeur enregistré avec succès !");

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de l'inscription : " + e.getMessage());
        }
    }
}