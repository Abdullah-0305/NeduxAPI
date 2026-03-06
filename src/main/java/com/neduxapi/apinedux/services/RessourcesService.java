package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.*;
import com.neduxapi.apinedux.entities.*;
import com.neduxapi.apinedux.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RessourcesService {

    private final RessourcesRepository ressourcesRepository;
    private final ProfRepository profRepository;
    private final EtablissementRepository etablissementRepository;

    private final String UPLOAD_DIR = "./cours_docs/";

    @Transactional
    public Ressources creerRessource(RessourceRequestDTO dto) {
        // 1. Vérification d'unicité
        if (ressourcesRepository.existsByTitre(dto.titre())) {
            throw new RuntimeException("Une ressource avec le titre '" + dto.titre() + "' existe déjà.");
        }

        // 2. Création si le titre est libre
        Ressources res = new Ressources();
        res.setTitre(dto.titre());
        res.setCoefficient(dto.coefficient());
        res.setEtablissement(etablissementRepository.findById(dto.idEtablissement())
                .orElseThrow(() -> new RuntimeException("Établissement non trouvé")));

        return ressourcesRepository.save(res);
    }

    @Transactional
    public void ajouterContenu(Integer idRes, String titre, String texte, MultipartFile file) throws IOException {
        Ressources res = ressourcesRepository.findById(idRes)
                .orElseThrow(() -> new RuntimeException("Ressource introuvable"));

        ContenuCours contenu = new ContenuCours();
        contenu.setTitre(titre);
        contenu.setTexte(texte);

        if (file != null && !file.isEmpty()) {
            File directory = new File(UPLOAD_DIR);
            if (!directory.exists()) directory.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path path = Paths.get(UPLOAD_DIR + fileName);
            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

            contenu.setUrlFichier(fileName);
        }

        res.getContenus().add(contenu);
        ressourcesRepository.save(res);
    }

    public List<RessourceResponseDTO> listerParEtablissement(Integer idEtab) {
        return ressourcesRepository.findByEtablissement_IdEtablissement(idEtab)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    private RessourceResponseDTO mapToResponseDTO(Ressources res) {

        List<ContenuResponseDTO> supports = res.getContenus().stream()
                .map(c -> new ContenuResponseDTO(
                        c.getIdContenu(),
                        c.getTitre(),
                        c.getTexte(),
                        c.getUrlFichier()
                ))
                .toList();

        return new RessourceResponseDTO(
                res.getIdRessources(),
                res.getTitre(),
                res.getCoefficient(),
                supports
        );
    }

    @Transactional
    public void supprimerParNom(String titre) {
        Ressources res = ressourcesRepository.findByTitre(titre)
                .orElseThrow(() -> new RuntimeException("Ressource non trouvée avec le titre : " + titre));

        // 1. Délier les évaluations (Notes) si nécessaire
        // Si tu veux garder les notes sans matière, mets l'ID à null.
        // Si tu veux tout supprimer :
        if (res.getEvaluations() != null) {
            res.getEvaluations().clear();
        }

        // 2. Suppression effective
        ressourcesRepository.delete(res);
    }
}