package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.entities.Admin;
import com.neduxapi.apinedux.services.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins") // Passage au pluriel
@CrossOrigin("*")
@Tag(name = "Admin", description = "Gestion du personnel administratif")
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

    @Operation(summary = "Rechercher par département", description = "Filtre les admins par département (ex: Informatique, Scolarité)")
    @GetMapping("/departement/{dept}")
    public List<Admin> getByDepartement(@PathVariable String dept) {
        return adminService.findByDepartement(dept);
    }

    @Operation(
            summary = "Mettre à jour un administrateur",
            description = "Met à jour les informations d'un admin. L'ID de l'URL est prioritaire sur celui du body."
    )
    @ApiResponse(responseCode = "200", description = "Admin mis à jour avec succès")
    @ApiResponse(responseCode = "404", description = "Admin non trouvé")
    @PutMapping("/{id}")
    public ResponseEntity<Admin> update(@PathVariable Integer id, @RequestBody Admin admin) {
        if (adminService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        admin.setIdUtilisateur(id);
        return ResponseEntity.ok(adminService.save(admin));
    }

    @Operation(summary = "Supprimer un admin")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (adminService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        adminService.delete(id);
        return ResponseEntity.noContent().build();
    }
}