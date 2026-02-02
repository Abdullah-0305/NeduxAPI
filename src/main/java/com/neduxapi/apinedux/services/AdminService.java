package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Admin;
import com.neduxapi.apinedux.repositories.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Admin save(Admin admin) {
        if (admin.getMotDePasse() != null && !admin.getMotDePasse().isEmpty()) {
            admin.setMotDePasse(passwordEncoder.encode(admin.getMotDePasse()));
        }

        if (admin.getNiveauAcces() == null) {
            admin.setNiveauAcces(1);
        }

        return adminRepository.save(admin);
    }

    public List<Admin> findAll() {
        return adminRepository.findAll();
    }

    public Admin findById(Integer id) {
        return adminRepository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        adminRepository.deleteById(id);
    }

    /**
     * Rechercher les admins d'un département spécifique
     */
    public List<Admin> findByDepartement(String dept) {
        return adminRepository.findAll().stream()
                .filter(a -> dept.equalsIgnoreCase(a.getDepartement()))
                .toList();
    }
}