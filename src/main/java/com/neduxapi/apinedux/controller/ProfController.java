package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.ProfDTO;
import com.neduxapi.apinedux.dto.ProfResponseDTO;
import com.neduxapi.apinedux.dto.RessourceResponseDTO;
import com.neduxapi.apinedux.entities.Etablissement;
import com.neduxapi.apinedux.entities.Prof;
import com.neduxapi.apinedux.entities.Ressources;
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

    @Operation(summary = "Mettre à jour un prof", description = "Met à jour les informations d'un prof existant via son DTO.")
    @ApiResponse(responseCode = "200", description = "Prof mis à jour avec succès")
    @ApiResponse(responseCode = "404", description = "Prof non trouvé")
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody ProfDTO dto) {
        Prof existingProf = profService.findById(id);
        if (existingProf == null) {
            return ResponseEntity.notFound().build();
        }

        // 1. Mise à jour des champs de base
        existingProf.setNom(dto.getNom());
        existingProf.setPrenom(dto.getPrenom());
        existingProf.setMail(dto.getMail());
        existingProf.setAdresse(dto.getAdresse());
        existingProf.setTelephone(dto.getTelephone());
        existingProf.setSpecialite(dto.getSpecialite());
        existingProf.setNomUtilisateur(dto.getNomUtilisateur());

        // 2. Gestion du mot de passe via le champ 'mdp'
        // Si le champ mdp n'est pas vide, on l'assigne pour que le service le hache
        if (dto.getMotDePasse() != null && !dto.getMotDePasse().isBlank()) {
            existingProf.setMotDePasse(dto.getMotDePasse());
        }

        try {
            Prof saved = profService.save(existingProf, dto.getIdsRessources());
            return ResponseEntity.ok(profService.findByIdDTO(saved.getIdUtilisateur()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de la mise à jour : " + e.getMessage());
        }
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

    @Operation(summary = "Inscription d'un professeur")
    @PostMapping("/register/{idEtablissement}")
    public ResponseEntity<?> register(
            @PathVariable Integer idEtablissement,
            @RequestBody ProfDTO dto) {

        try {
            Prof prof = new Prof();
            prof.setNom(dto.getNom());
            prof.setPrenom(dto.getPrenom());
            prof.setMail(dto.getMail());
            // Utilisation du nomUtilisateur du DTO, ou du mail par défaut
            prof.setNomUtilisateur(dto.getNomUtilisateur() != null ? dto.getNomUtilisateur() : dto.getMail());

            // On utilise le champ 'mdp' pour le mot de passe initial
            prof.setMotDePasse(dto.getMotDePasse());

            prof.setAdresse(dto.getAdresse());
            prof.setTelephone(dto.getTelephone());
            prof.setSpecialite(dto.getSpecialite());

            Etablissement etab = new Etablissement();
            etab.setIdEtablissement(idEtablissement);
            prof.setEtablissement(etab);

            Prof saved = profService.save(prof, dto.getIdsRessources());
            return ResponseEntity.status(HttpStatus.CREATED).body("Professeur enregistré avec succès !");

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de l'inscription : " + e.getMessage());
        }
    }

    @Operation(summary = "Récupérer les profs par ressource (matière)")
    @GetMapping("/ressource/{idRessource}")
    public List<ProfResponseDTO> getByRessource(@PathVariable Integer idRessource) {
        return profService.findByRessource(idRessource);
    }

    @Operation(summary = "Récupérer la liste détaillée des ressources d'un professeur")
    @GetMapping("/{id}/ressources-detail")
    public ResponseEntity<List<RessourceResponseDTO>> getRessourcesDetails(@PathVariable Integer id) {
        List<RessourceResponseDTO> ressources = profService.findRessourcesDetailByProfId(id);
        if (ressources.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(ressources);
    }
}