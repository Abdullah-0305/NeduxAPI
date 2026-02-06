package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.LoginRequest;
import com.neduxapi.apinedux.dto.RegisterRequest;
import com.neduxapi.apinedux.entities.*;
import com.neduxapi.apinedux.security.JwtService;
import com.neduxapi.apinedux.services.*;
import com.neduxapi.apinedux.repositories.EtablissementRepository;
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
    private EtablissementRepository etablissementRepository;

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
            // 1. Authentification
            Utilisateur user = utilisateurService.login(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
            );

            // 2. Génération du Token
            String token = jwtService.generateToken(user.getNomUtilisateur());

            // 3. Construction de la réponse
            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("username", user.getNomUtilisateur());
            response.put("type", user.getClass().getSimpleName()); // "Etudiant", "Prof" ou "Admin"

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    @Operation(
            summary = "Inscription d'un nouvel utilisateur",
            description = "Vérifie le code établissement et crée un compte spécifique (Etudiant, Prof ou Admin).",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Utilisateur créé avec succès"),
                    @ApiResponse(responseCode = "400", description = "Code établissement invalide ou rôle non reconnu"),
                    @ApiResponse(responseCode = "500", description = "Erreur interne serveur")
            }
    )
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            // 1. Récupération de l'objet Etablissement via le code fourni
            Etablissement etab = etablissementRepository.findByCodeEtablissement(request.getCodeEtablissement())
                    .orElse(null);

            if (etab == null) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Erreur : Le code établissement '" + request.getCodeEtablissement() + "' n'existe pas.");
            }

            // 2. Création de l'entité selon le rôle
            switch (request.getRole().toUpperCase()) {
                case "ETUDIANT":
                    Etudiant etu = new Etudiant();
                    mapCommonFields(request, etu, etab);
                    // Mapper les champs spécifiques si présents dans RegisterRequest
                    if (request.getNumeroEtudiant() != null) etu.setNumeroEtudiant(request.getNumeroEtudiant());
                    return ResponseEntity.ok(etudiantService.save(etu));

                case "PROF":
                    Prof prof = new Prof();
                    mapCommonFields(request, prof, etab);
                    if (request.getSpecialite() != null) prof.setSpecialite(request.getSpecialite());
                    return ResponseEntity.ok(profService.save(prof));

                case "ADMIN":
                    Admin admin = new Admin();
                    mapCommonFields(request, admin, etab);
                    if (request.getDepartement() != null) admin.setDepartement(request.getDepartement());
                    return ResponseEntity.ok(adminService.save(admin));

                default:
                    return ResponseEntity.badRequest().body("Erreur : Rôle '" + request.getRole() + "' non reconnu.");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de l'inscription : " + e.getMessage());
        }
    }

    /**
     * Méthode utilitaire pour mapper les champs communs hérités de Utilisateur
     */
    private void mapCommonFields(RegisterRequest request, Utilisateur user, Etablissement etab) {
        user.setNom(request.getNom());
        user.setPrenom(request.getPrenom());
        user.setNomUtilisateur(request.getNomUtilisateur());
        user.setMotDePasse(request.getMotDePasse());
        user.setMail(request.getMail());
        user.setEtablissement(etab);
    }
}