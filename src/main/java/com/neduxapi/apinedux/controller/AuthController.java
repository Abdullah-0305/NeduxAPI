package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.LoginRequest;
import com.neduxapi.apinedux.dto.RegisterRequest;
import com.neduxapi.apinedux.entities.Admin;
import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.entities.Prof;
import com.neduxapi.apinedux.entities.Utilisateur;
import com.neduxapi.apinedux.security.JwtService;
import com.neduxapi.apinedux.services.AdminService;
import com.neduxapi.apinedux.services.EtudiantService;
import com.neduxapi.apinedux.services.ProfService;
import com.neduxapi.apinedux.services.UtilisateurService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
@Tag(name = "Authentification", description = "Endpoints pour l'inscription et la connexion des utilisateurs")
public class AuthController {

    @Autowired
    private UtilisateurService utilisateurService;
    @Autowired
    private EtudiantService etudiantService;
    @Autowired
    private ProfService profService;
    @Autowired
    private AdminService adminService;
    @Autowired
    private JwtService jwtService;

    @Operation(
            summary = "Connexion utilisateur",
            description = "Vérifie les identifiants et génère un token JWT en cas de succès.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Connexion réussie",
                            content = @Content(schema = @Schema(implementation = Map.class))),
                    @ApiResponse(responseCode = "401", description = "Identifiants invalides")
            }
    )
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            Utilisateur user = utilisateurService.login(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
            );

            String token = jwtService.generateToken(user.getNomUtilisateur());

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("username", user.getNomUtilisateur());
            response.put("type", user.getClass().getSimpleName());

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    @Operation(
            summary = "Inscription d'un nouvel utilisateur",
            description = "Crée un utilisateur (Etudiant, Prof ou Admin) selon le rôle spécifié dans la requête.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Utilisateur créé avec succès"),
                    @ApiResponse(responseCode = "400", description = "Rôle invalide ou données manquantes"),
                    @ApiResponse(responseCode = "500", description = "Erreur serveur lors de la création")
            }
    )
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            switch (request.getRole().toUpperCase()) {
                case "ETUDIANT":
                    Etudiant etu = new Etudiant();
                    mapCommonFields(request, etu);
                    // N'oublie pas de mapper les champs spécifiques ici si besoin
                    return ResponseEntity.ok(etudiantService.save(etu));

                case "PROF":
                    Prof prof = new Prof();
                    mapCommonFields(request, prof);
                    return ResponseEntity.ok(profService.save(prof));

                case "ADMIN":
                    Admin admin = new Admin();
                    mapCommonFields(request, admin);
                    return ResponseEntity.ok(adminService.save(admin));

                default:
                    return ResponseEntity.badRequest().body("Rôle non reconnu");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    private void mapCommonFields(RegisterRequest request, Utilisateur user) {
        user.setNom(request.getNom());
        user.setPrenom(request.getPrenom());
        user.setNomUtilisateur(request.getNomUtilisateur());
        user.setMotDePasse(request.getMotDePasse());
        user.setMail(request.getMail());
        user.setCodeEtablissement(request.getCodeEtablissement());
    }
}