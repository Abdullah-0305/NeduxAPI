package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Admin;
import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class EtudiantService {
    @Autowired
    private EtudiantRepository etudiantRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public Etudiant save(Etudiant etudiant) {
        String passwordClair = etudiant.getMotDePasse();
        String passwordCrypte = passwordEncoder.encode(passwordClair);
        etudiant.setMotDePasse(passwordCrypte);

        if (etudiant.getNumeroEtudiant() == null) {
            etudiant.setNumeroEtudiant("ETU-" + System.currentTimeMillis());
        }

        return etudiantRepository.save(etudiant);
    }

    public List<Etudiant> findByClasse(Integer idClasse) {
        // On récupère les étudiants d'une classe précise
        return etudiantRepository.findAll().stream()
                .filter(e -> e.getClasse() != null && e.getClasse().getIdClasse().equals(idClasse))
                .toList();
    }

    public List<Etudiant> findAll() {
        return etudiantRepository.findAll();
    }

    public Etudiant findById(Integer id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        etudiantRepository.deleteById(id);
    }

    public Etudiant findByNumeroEtudiant(String numero) {
        return etudiantRepository.findByNumeroEtudiant(numero).orElse(null);
    }
}
