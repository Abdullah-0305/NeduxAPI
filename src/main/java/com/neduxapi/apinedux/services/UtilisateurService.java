package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Utilisateur;
import com.neduxapi.apinedux.repositories.UtilisateurRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class UtilisateurService {
    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private final String profileUploadPath = "uploads/profiles/";

    public List<Utilisateur> findAll() {
        return utilisateurRepository.findAll();
    }

    public void delete(Integer id) {
        utilisateurRepository.deleteById(id);
    }

    public boolean existsByUsername(String username){
        return utilisateurRepository.existsByNomUtilisateur(username);
    }

    public Utilisateur login(String username, String passwordEnClair) {
        // 1. Chercher l'utilisateur par son nom d'utilisateur
        Utilisateur utilisateur = utilisateurRepository.findByNomUtilisateur(username)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // 2. Vérifier si le mot de passe correspond
        // On utilise .matches(clair, crypte) car on ne peut pas "décrypter" du BCrypt
        if (passwordEncoder.matches(passwordEnClair, utilisateur.getMotDePasse())) {
            return utilisateur; // Connexion réussie
        } else {
            throw new RuntimeException("Mot de passe incorrect");
        }
    }

    public boolean doitEtreHache(String password) {
        // Un hash BCrypt commence généralement par $2a$ ou $2b$
        // Si le password ne commence pas par ça, c'est du clair, donc on hache
        return password != null && !password.startsWith("$2a$") && !password.startsWith("$2b$");
    }

    @Transactional
    public void updatePassword(Integer idUser, String oldPassword, String newPassword) {
        Utilisateur user = utilisateurRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // Vérification de l'ancien mot de passe
        if (!passwordEncoder.matches(oldPassword, user.getMotDePasse())) {
            throw new RuntimeException("L'ancien mot de passe est incorrect.");
        }

        // Hachage du nouveau
        user.setMotDePasse(passwordEncoder.encode(newPassword));
        utilisateurRepository.save(user);
    }

    // --- MODIFICATION DES INFOS PERSONNELLES ---
    @Transactional
    public Utilisateur updateProfile(Integer idUser, String email, String tel, String adresse) {
        Utilisateur user = utilisateurRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        if (email != null){
            user.setMail(email);
            user.setNomUtilisateur(email);
        }
        if (tel != null) user.setTelephone(tel);
        if (adresse != null) user.setAdresse(adresse);

        return utilisateurRepository.save(user);
    }

    @Transactional
    public String updateProfilePicture(Integer idUser, MultipartFile file) {
        Utilisateur user = utilisateurRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        if (file != null && !file.isEmpty()) {
            try {
                // 1. Créer le dossier s'il n'existe pas
                Path uploadPath = Paths.get(profileUploadPath).toAbsolutePath().normalize();
                Files.createDirectories(uploadPath);

                // 2. Nommer le fichier : profile_ID.png (on écrase l'ancienne si elle existe)
                String extension = StringUtils.getFilenameExtension(file.getOriginalFilename());
                String fileName = "profile_" + idUser + "." + extension;

                // 3. Sauvegarder
                Path targetLocation = uploadPath.resolve(fileName);
                Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

                // 4. Mettre à jour le chemin en BDD
                String relativePath = "/" + profileUploadPath + fileName;
                user.setProfilePicture(relativePath);
                utilisateurRepository.save(user);

                return relativePath;
            } catch (IOException ex) {
                throw new RuntimeException("Erreur lors de l'upload de l'image de profil", ex);
            }
        }
        return null;
    }
}
