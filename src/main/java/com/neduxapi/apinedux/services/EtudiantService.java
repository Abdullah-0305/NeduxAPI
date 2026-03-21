package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class EtudiantService {
    @Autowired
    private EtudiantRepository etudiantRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UtilisateurService utilisateurService;

    @Transactional
    public Etudiant save(Etudiant etudiant) {
        // 1. Unicité du nom d'utilisateur (Création uniquement)
        if (etudiant.getIdUtilisateur() == null && etudiantRepository.existsByNomUtilisateur(etudiant.getNomUtilisateur())) {
            throw new RuntimeException("Ce nom d'utilisateur est déjà utilisé.");
        }

        // 2. Gestion du mot de passe
        if (etudiant.getMotDePasse() != null && !etudiant.getMotDePasse().isEmpty()) {
            if (etudiant.getIdUtilisateur() == null || utilisateurService.doitEtreHache(etudiant.getMotDePasse())) {
                etudiant.setMotDePasse(passwordEncoder.encode(etudiant.getMotDePasse()));
            }
        } else if (etudiant.getIdUtilisateur() != null) {
            // Update sans changement de mdp : on récupère celui en base
            Etudiant old = etudiantRepository.findById(etudiant.getIdUtilisateur()).orElseThrow();
            etudiant.setMotDePasse(old.getMotDePasse());
        }

        // 3. Génération matricule si absent
        if (etudiant.getNumeroEtudiant() == null || etudiant.getNumeroEtudiant().isEmpty()) {
            etudiant.setNumeroEtudiant("ETU-" + System.currentTimeMillis());
        }

        return etudiantRepository.save(etudiant);
    }

    public List<Etudiant> findAll() { return etudiantRepository.findAll(); }
    public Etudiant findById(Integer id) { return etudiantRepository.findById(id).orElse(null); }
    public void delete(Integer id) { etudiantRepository.deleteById(id); }
    public List<Etudiant> findByEtablissement(Integer idEtab) { return etudiantRepository.findByClasse_Etablissement_IdEtablissement(idEtab); }
    public List<Etudiant> findByClasseAndEtablissement(Integer idCl, Integer idEtab) { return etudiantRepository.findByClasse_IdClasseAndClasse_Etablissement_IdEtablissement(idCl, idEtab); }
}