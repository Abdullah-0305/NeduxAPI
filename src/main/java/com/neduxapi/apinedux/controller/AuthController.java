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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*") // Pour autoriser ton futur front-end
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

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            // 1. Vérifier les identifiants via ton service utilisateur
            Utilisateur user = utilisateurService.login(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
            );

            // 2. Générer le token si le login est OK
            String token = jwtService.generateToken(user.getNomUtilisateur());

            // 3. Renvoyer une réponse propre
            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("username", user.getNomUtilisateur());
            response.put("type", user.getClass().getSimpleName()); // Renvoie "Etudiant", "Prof", etc.

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            switch (request.getRole().toUpperCase()) {
                case "ETUDIANT":
                    Etudiant etu = new Etudiant();
                    mapCommonFields(request, etu);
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

    // Petite méthode utilitaire pour ne pas répéter le code
    private void mapCommonFields(RegisterRequest request, Utilisateur user) {
        user.setNom(request.getNom());
        user.setPrenom(request.getPrenom());
        user.setNomUtilisateur(request.getNomUtilisateur());
        user.setMotDePasse(request.getMotDePasse());
        user.setMail(request.getMail());
        user.setCodeEtablissement(request.getCodeEtablissement());
    }
}
