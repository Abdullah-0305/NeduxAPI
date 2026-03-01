package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.ProfResponseDTO;
import com.neduxapi.apinedux.entities.Prof;
import com.neduxapi.apinedux.entities.Ressources;
import com.neduxapi.apinedux.repositories.ProfRepository;
import com.neduxapi.apinedux.repositories.RessourcesRepository;
import com.neduxapi.apinedux.repositories.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProfService {

    @Autowired
    private ProfRepository profRepository;

    @Autowired
    private RessourcesRepository ressourcesRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UtilisateurService utilisateurService;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Transactional
    public Prof save(Prof prof, List<Integer> idsRessources) {
        // 1. Vérification d'unicité (uniquement pour une création)
        if (prof.getIdUtilisateur() == null && utilisateurRepository.existsByNomUtilisateur(prof.getNomUtilisateur())) {
            throw new RuntimeException("Ce nom d'utilisateur est déjà utilisé.");
        }

        // 2. Gestion du hachage du mot de passe
        if (prof.getIdUtilisateur() == null || utilisateurService.doitEtreHache(prof.getMotDePasse())) {
            prof.setMotDePasse(passwordEncoder.encode(prof.getMotDePasse()));
        }

        // 3. Gestion de l'affectation des ressources (Many-to-Many)
        if (idsRessources != null && !idsRessources.isEmpty()) {
            List<Ressources> ressources = ressourcesRepository.findAllById(idsRessources);
            prof.setRessources(ressources);
        }

        return profRepository.save(prof);
    }

    // --- MÉTHODES POUR LE FRONT-END (DTO) ---

    public List<ProfResponseDTO> findAllDTO() {
        return profRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public ProfResponseDTO findByIdDTO(Integer id) {
        return profRepository.findById(id)
                .map(this::mapToResponseDTO)
                .orElse(null);
    }

    // --- LOGIQUE INTERNE ---

    public List<Prof> findAll() {
        return profRepository.findAll();
    }

    public Prof findById(Integer id) {
        return profRepository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        profRepository.deleteById(id);
    }

    /**
     * Transforme un Prof en DTO avec les noms des ressources concaténés par des virgules.
     */
    private ProfResponseDTO mapToResponseDTO(Prof prof) {
        String ressourcesString = "";

        if (prof.getRessources() != null && !prof.getRessources().isEmpty()) {
            ressourcesString = prof.getRessources().stream()
                    .map(Ressources::getTitre)
                    .collect(Collectors.joining(", "));
        }

        return new ProfResponseDTO(
                prof.getIdUtilisateur(),
                prof.getNom(),
                prof.getPrenom(),
                prof.getMail(),
                prof.getTelephone(),
                prof.getSpecialite(),
                ressourcesString
        );
    }
}