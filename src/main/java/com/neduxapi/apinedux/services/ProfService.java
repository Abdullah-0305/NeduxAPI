package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.entities.Prof;
import com.neduxapi.apinedux.repositories.ProfRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfService {
    @Autowired
    private ProfRepository profRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Prof save(Prof prof) {
        String passwordClair = prof.getMotDePasse();
        String passwordCrypte = passwordEncoder.encode(passwordClair);
        prof.setMotDePasse(passwordCrypte);
        return profRepository.save(prof);
    }

    public List<Prof> findBySpecialite(String specialite) {
        return profRepository.findAll().stream()
                .filter(p -> specialite.equals(p.getSpecialite()))
                .toList();
    }

    public List<Prof> findAll() {
        return profRepository.findAll();
    }

    public Prof findById(Integer id) {
        return profRepository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        profRepository.deleteById(id);
    }
}
