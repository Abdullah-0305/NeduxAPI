package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Admin;
import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.services.AdminService;
import com.neduxapi.apinedux.services.AnneeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
@Tag(name = "Admin", description = "Gestion des admins")
@SecurityRequirement(name = "bearerAuth")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Operation(summary = "Récupérer tous les admins")
    @GetMapping
    public List<Admin> getAll() {
        return adminService.findAll();
    }

    @Operation(summary = "Récupérer un admin par son ID")
    @GetMapping("/{id}")
    public ResponseEntity<Admin> getById(@PathVariable Integer id) {
        Admin admin = adminService.findById(id);
        return admin != null ? ResponseEntity.ok(admin) : ResponseEntity.notFound().build();
    }

    @Operation(
            summary = "Mettre à jour un administrateur",
            description = "Met à jour les informations d'un admin existant. L'ID doit être présent dans l'objet envoyé."
    )
    @ApiResponse(responseCode = "200", description = "Admin mis à jour avec succès")
    @ApiResponse(responseCode = "404", description = "Admin non trouvé")
    @PutMapping("/{id}") // On utilise PUT pour la mise à jour
    public ResponseEntity<Admin> update(@PathVariable Integer id, @RequestBody Admin admin) {
        // On vérifie si l'admin existe avant de mettre à jour
        if (adminService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        // On s'assure que l'ID de l'objet est celui de l'URL
        admin.setIdUtilisateur(id);

        return ResponseEntity.ok(adminService.save(admin));
    }

    @Operation(summary = "Supprimer un admin")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        adminService.delete(id);
        return ResponseEntity.ok().build();
    }
}