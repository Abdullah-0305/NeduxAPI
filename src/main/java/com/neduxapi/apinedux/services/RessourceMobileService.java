package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.CourseMaterialDTO;
import com.neduxapi.apinedux.dto.CourseResourceDTO;
import com.neduxapi.apinedux.entities.DossierRessource;
import com.neduxapi.apinedux.entities.FichierRessource;
import com.neduxapi.apinedux.entities.Ressources;
import com.neduxapi.apinedux.repositories.DossierRepository;
import com.neduxapi.apinedux.repositories.FichierRepository;
import com.neduxapi.apinedux.repositories.RessourcesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RessourceMobileService {
    private final RessourcesRepository ressourcesRepository;
    private final DossierRepository dossierRepository;
    private final FichierRepository fichierRepository;

    public List<CourseMaterialDTO> getContenusPourClasse(Integer idClasse) {
        List<Ressources> matieres = ressourcesRepository.findByClasseId(idClasse);

        return matieres.stream().map(matiere -> {
            CourseMaterialDTO mDto = new CourseMaterialDTO();
            mDto.setIdRessource(matiere.getIdRessources());
            mDto.setTitre(matiere.getTitre());
            mDto.setDescription(matiere.getDescription());

            // 1. Charger tout le contenu de la matière en une seule fois pour les perfs
            List<DossierRessource> tousDossiers = dossierRepository.findByRessource_IdRessources(matiere.getIdRessources());
            List<FichierRessource> tousFichiers = fichierRepository.findByRessource_IdRessources(matiere.getIdRessources());

            // 2. Filtrer les éléments RACINES (Dossiers sans parent et Fichiers sans dossier)
            List<CourseResourceDTO> rootResources = new ArrayList<>();

            // Ajout des dossiers racines (qui vont eux-mêmes appeler leurs enfants récursivement)
            rootResources.addAll(tousDossiers.stream()
                    .filter(d -> d.getParent() == null)
                    .map(d -> mapDossierToResource(d, tousDossiers, tousFichiers))
                    .collect(Collectors.toList()));

            // Ajout des fichiers racines
            rootResources.addAll(tousFichiers.stream()
                    .filter(f -> f.getDossier() == null)
                    .map(this::mapFichierToResource)
                    .collect(Collectors.toList()));

            mDto.setResources(rootResources);
            return mDto;
        }).collect(Collectors.toList());
    }

    private CourseResourceDTO mapDossierToResource(DossierRessource d, List<DossierRessource> tousDossiers, List<FichierRessource> tousFichiers) {
        CourseResourceDTO dto = new CourseResourceDTO();
        dto.setIdDossier(d.getIdDossier());
        dto.setNom(d.getNom());
        dto.setFolder(true);

        // --- RÉCURSIVITÉ ---
        List<CourseResourceDTO> children = new ArrayList<>();

        // 1. Ajouter les SOUS-DOSSIERS de ce dossier
        children.addAll(tousDossiers.stream()
                .filter(sd -> sd.getParent() != null && sd.getParent().getIdDossier().equals(d.getIdDossier()))
                .map(sd -> mapDossierToResource(sd, tousDossiers, tousFichiers)) // Appel récursif
                .collect(Collectors.toList()));

        // 2. Ajouter les FICHIERS de ce dossier
        children.addAll(tousFichiers.stream()
                .filter(f -> f.getDossier() != null && f.getDossier().getIdDossier().equals(d.getIdDossier()))
                .map(this::mapFichierToResource)
                .collect(Collectors.toList()));

        dto.setFichiers(children); // Dans ton Flutter c'est 'children', assure-toi que le DTO Java matche
        return dto;
    }

    private CourseResourceDTO mapFichierToResource(FichierRessource f) {
        CourseResourceDTO dto = new CourseResourceDTO();
        dto.setIdFichier(f.getIdFichier());
        dto.setNom(f.getNom());
        dto.setFolder(false);
        dto.setType(f.getType());
        dto.setUrl(f.getUrl());
        dto.setTailleOctets(f.getTailleOctets());
        return dto;
    }
}