package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.LoginRequest;
import com.neduxapi.apinedux.dto.RegisterRequest;
import com.neduxapi.apinedux.entities.*;
import com.neduxapi.apinedux.security.JwtService;
import com.neduxapi.apinedux.services.*;
import com.neduxapi.apinedux.repositories.EtablissementRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
@RequiredArgsConstructor
@Tag(name = "Authentification", description = "Endpoints pour l'inscription et la connexion des utilisateurs")
public class AuthController {

    private final UtilisateurService utilisateurService;
    private final EtudiantService etudiantService;
    private final ProfService profService;
    private final AdminService adminService;
    private final EtablissementRepository etablissementRepository;
    private final JwtService jwtService;

    @Operation(
            summary = "Connexion utilisateur",
            description = "Vérifie les identifiants et génère un token JWT. Retourne aussi les infos de la filière.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Connexion réussie"),
                    @ApiResponse(responseCode = "401", description = "Identifiants invalides")
            }
    )
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            // 1. Authentification via le service
            Utilisateur user = utilisateurService.login(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
            );

            // 2. Génération du Token JWT
            String token = jwtService.generateToken(user.getNomUtilisateur());

            // 3. Construction de la réponse enrichie
            Map<String, Object> response = new HashMap<>();
            response.put("nom", user.getNom());
            response.put("prenom", user.getPrenom());
            response.put("token", token);
            response.put("id", user.getIdUtilisateur());
            response.put("username", user.getNomUtilisateur());
            response.put("role", user.getRole()); // Utilise ta méthode getRole() ou getSimpleName
            response.put("telephone", user.getTelephone());
            response.put("adresse", user.getAdresse());
            response.put("profilePicture", user.getProfilePicture());

            // --- AJOUT SPÉCIFIQUE ÉTUDIANT ---
            if (user instanceof Etudiant etu) {
                if (etu.getClasse() != null) {
                    response.put("classeId", etu.getClasse().getIdClasse());
                    response.put("classeNom", etu.getClasse().getNomClasse());
                }
            }
            // ---------------------------------

            if (user.getEtablissement() != null) {
                response.put("etablissementId", user.getEtablissement().getIdEtablissement());
                response.put("etablissementNom", user.getEtablissement().getNomEtablissement());
            }

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Erreur : " + e.getMessage());
        }
    }

    @Operation(
            summary = "Inscription d'un nouvel utilisateur",
            description = "Inscrit un utilisateur dans une filière (Etablissement) spécifique via son code unique.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Utilisateur créé avec succès"),
                    @ApiResponse(responseCode = "400", description = "Données invalides")
            }
    )
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            // 1. Vérification de l'existence du code établissement (Filière)
            Etablissement etab = etablissementRepository.findByCodeEtablissement(request.getCodeEtablissement())
                    .orElseThrow(() -> new RuntimeException("Le code établissement '" + request.getCodeEtablissement() + "' est invalide."));

            // 2. Création et mapping selon le rôle
            String role = request.getRole().toUpperCase();

            switch (role) {
                case "ETUDIANT":
                    Etudiant etu = new Etudiant();
                    mapCommonFields(request, etu, etab);
                    // Le service se charge du hashage et de la génération du numéro étudiant
                    return ResponseEntity.ok(etudiantService.save(etu));


                case "ADMIN":
                    Admin admin = new Admin();
                    mapCommonFields(request, admin, etab);
                    return ResponseEntity.ok(adminService.save(admin));

                default:
                    return ResponseEntity.badRequest().body("Erreur : Le rôle '" + role + "' n'est pas supporté par le système.");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * Méthode utilitaire pour mapper les champs communs hérités de Utilisateur.
     * Le mot de passe sera hashé plus tard dans les services respectifs lors du .save().
     */
    private void mapCommonFields(RegisterRequest request, Utilisateur user, Etablissement etab) {
        user.setNom(request.getNom());
        user.setPrenom(request.getPrenom());
        user.setNomUtilisateur(request.getNomUtilisateur());
        user.setMotDePasse(request.getMotDePasse()); // Sera hashé par le service
        user.setMail(request.getMail());
        user.setEtablissement(etab);
    }

    @Operation(summary = "Modifier son mot de passe (Tous rôles)")
    @PatchMapping("/account/password")
    public ResponseEntity<?> changePassword(
            @RequestParam Integer idUser,
            @RequestBody Map<String, String> passwords) {
        try {
            utilisateurService.updatePassword(
                    idUser,
                    passwords.get("oldPassword"),
                    passwords.get("newPassword")
            );
            return ResponseEntity.ok(Map.of("message", "Mot de passe mis à jour avec succès"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @Operation(summary = "Modifier ses informations de profil (Tous rôles)")
    @PatchMapping("/account/profile")
    public ResponseEntity<?> updateProfile(
            @RequestParam Integer idUser,
            @RequestBody Map<String, String> data) {
        try {
            Utilisateur updated = utilisateurService.updateProfile(
                    idUser,
                    data.get("mail"),
                    data.get("telephone"),
                    data.get("adresse")
            );
            // On retourne un message de succès simple
            return ResponseEntity.ok(Map.of("message", "Profil mis à jour"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @Operation(summary = "Uploader une photo de profil")
    @PostMapping(value = "/account/profile-picture", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadProfilePicture(
            @RequestParam Integer idUser,
            @RequestPart("file") MultipartFile file) {
        try {
            String path = utilisateurService.updateProfilePicture(idUser, file);
            return ResponseEntity.ok(Map.of("profilePicture", path));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}