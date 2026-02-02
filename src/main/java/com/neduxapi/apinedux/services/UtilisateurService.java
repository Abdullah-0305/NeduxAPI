package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Utilisateur;
import com.neduxapi.apinedux.repositories.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UtilisateurService {
    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Utilisateur> findAll() {
        return utilisateurRepository.findAll();
    }

    public void delete(Integer id) {
        utilisateurRepository.deleteById(id);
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
}
