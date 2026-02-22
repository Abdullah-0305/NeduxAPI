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
}
