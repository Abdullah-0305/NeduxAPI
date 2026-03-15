package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.ContenuResponseDTO;
import com.neduxapi.apinedux.dto.ProfResponseDTO;
import com.neduxapi.apinedux.dto.RessourceResponseDTO;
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
        // 1. Unicité (Création seulement)
        if (prof.getIdUtilisateur() == null && utilisateurRepository.existsByNomUtilisateur(prof.getNomUtilisateur())) {
            throw new RuntimeException("Ce nom d'utilisateur est déjà utilisé.");
        }

        // 2. Gestion du mot de passe
        if (prof.getMotDePasse() != null && !prof.getMotDePasse().isEmpty()) {
            // Si c'est du texte en clair (nouveau mdp ou création), on hache
            if (utilisateurService.doitEtreHache(prof.getMotDePasse())) {
                prof.setMotDePasse(passwordEncoder.encode(prof.getMotDePasse()));
            }
        } else if (prof.getIdUtilisateur() != null) {
            // UPDATE : Si le mdp reçu est vide, on récupère l'ancien mdp en base pour ne pas l'effacer
            Prof enBase = profRepository.findById(prof.getIdUtilisateur()).orElseThrow();
            prof.setMotDePasse(enBase.getMotDePasse());
        }

        // 3. Ressources
        if (idsRessources != null) {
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

    public List<ProfResponseDTO> findByRessource(Integer idRessource) {
        return profRepository.findByRessources_IdRessources(idRessource)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public List<RessourceResponseDTO> findRessourcesDetailByProfId(Integer idProf) {
        Prof prof = profRepository.findById(idProf).orElse(null);

        if (prof == null || prof.getRessources() == null) {
            return java.util.Collections.emptyList();
        }

        return prof.getRessources().stream()
                .map(r -> new RessourceResponseDTO(
                        r.getIdRessources(),
                        r.getTitre(),
                        r.getCoefficient(),
                        r.getContenus().stream()
                                .map(c -> new ContenuResponseDTO(c.getIdContenu(),c.getTexte(), c.getTitre(), c.getUrlFichier())) // À adapter selon ton ContenuResponseDTO
                                .toList()
                ))
                .toList();
    }

    /**
     * Transforme un Prof en DTO avec les noms des ressources concaténés par des virgules.
     */
    private ProfResponseDTO mapToResponseDTO(Prof prof) {
        // 1. On extrait les noms pour l'affichage
        List<String> noms = prof.getRessources().stream()
                .map(Ressources::getTitre)
                .toList();

        // 2. On extrait les IDs pour la logique de modification
        List<Integer> ids = prof.getRessources().stream()
                .map(Ressources::getIdRessources)
                .toList();

        return new ProfResponseDTO(
                prof.getIdUtilisateur(),
                prof.getNom(),
                prof.getPrenom(),
                prof.getMail(),
                prof.getTelephone(),
                prof.getSpecialite(),
                prof.getNomUtilisateur(),
                prof.getAdresse(),
                noms, // Envoi de la liste ["Maths", "Physique"]
                ids   // Envoi de la liste [1, 5]
        );
    }
}