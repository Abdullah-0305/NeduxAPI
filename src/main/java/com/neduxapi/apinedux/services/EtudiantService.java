package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.ClasseDTO;
import com.neduxapi.apinedux.dto.EtudiantDTO;
import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EtudiantService {
    @Autowired
    private EtudiantRepository etudiantRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UtilisateurService utilisateurService;

    // --- MAPPING ---

    public EtudiantDTO mapToDTO(Etudiant e) {
        if (e == null) return null;
        EtudiantDTO dto = new EtudiantDTO();
        dto.setId(e.getIdUtilisateur());
        dto.setNom(e.getNom());
        dto.setPrenom(e.getPrenom());
        dto.setMail(e.getMail());
        dto.setNomUtilisateur(e.getNomUtilisateur());
        dto.setAdresse(e.getAdresse());
        dto.setTelephone(e.getTelephone());
        dto.setNumeroEtudiant(e.getNumeroEtudiant());

        if (e.getClasse() != null) {
            dto.setIdClasse(e.getClasse().getIdClasse());
            dto.setNomClasse(e.getClasse().getNomClasse());
            // Ajout de l'objet ClasseDTO complet
            dto.setClasse(new ClasseDTO(
                    e.getClasse().getIdClasse(),
                    e.getClasse().getNomClasse(),
                    e.getClasse().getNiveau()
            ));
        }

        if (e.getAbsences() != null) {
            dto.setNombresAbsences(e.getAbsences().size());
        } else {
            dto.setNombresAbsences(0);
        }

        return dto;
    }

    // --- LOGIQUE SAUVEGARDE ---

    @Transactional
    public EtudiantDTO save(Etudiant etudiant) {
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
            Etudiant old = etudiantRepository.findById(etudiant.getIdUtilisateur()).orElseThrow();
            etudiant.setMotDePasse(old.getMotDePasse());
        }

        // 3. Génération matricule si absent
        if (etudiant.getNumeroEtudiant() == null || etudiant.getNumeroEtudiant().isEmpty()) {
            etudiant.setNumeroEtudiant("ETU-" + System.currentTimeMillis());
        }

        Etudiant saved = etudiantRepository.save(etudiant);
        return mapToDTO(saved);
    }

    // --- LECTURE ---

    public List<EtudiantDTO> findAll() {
        return etudiantRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public Etudiant findById(Integer id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    public EtudiantDTO findByIdDto(Integer id) {
        return etudiantRepository.findById(id).map(this::mapToDTO).orElse(null);
    }

    public void delete(Integer id) {
        etudiantRepository.deleteById(id);
    }

    public List<EtudiantDTO> findByEtablissement(Integer idEtab) {
        return etudiantRepository.findByClasse_Etablissement_IdEtablissement(idEtab)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<EtudiantDTO> findByClasseAndEtablissement(Integer idCl, Integer idEtab) {
        return etudiantRepository.findByClasse_IdClasseAndClasse_Etablissement_IdEtablissement(idCl, idEtab)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }
}