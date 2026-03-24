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
        res.setEtablissement(etablissementRepository.findById(dto.idEtablissement())
                .orElseThrow(() -> new RuntimeException("Établissement non trouvé")));

        return ressourcesRepository.save(res);
    }

    public List<RessourceResponseDTO> listerParEtablissement(Integer idEtab) {
        return ressourcesRepository.findByEtablissement_IdEtablissement(idEtab)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    private RessourceResponseDTO mapToResponseDTO(Ressources res) {

        return new RessourceResponseDTO(
                res.getIdRessources(),
                res.getTitre(),
                res.getDescription()
        );
    }

    @Transactional
    public void supprimerParNom(String titre) {
        // 1. Récupérer la ressource
        Ressources res = ressourcesRepository.findByTitre(titre)
                .orElseThrow(() -> new RuntimeException("Ressource non trouvée : " + titre));

        // 2. FORCER LA SUPPRESSION DES LIENS EN BASE DE DONNÉES
        // On détruit les liens côté Professeurs
        ressourcesRepository.deleteLiensProfesseurs(res.getIdRessources());

        // On détruit les liens côté Classes (L'erreur actuelle)
        ressourcesRepository.deleteLiensClasses(res.getIdRessources());

        // 3. SUPPRESSION FINALE
        // La ressource est totalement isolée, on peut la supprimer en paix !
        ressourcesRepository.delete(res);
    }
}