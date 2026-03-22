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

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RessourceMobileService {
    private final RessourcesRepository ressourcesRepository;
    private final DossierRepository dossierRepository;
    private final FichierRepository fichierRepository;

    public List<CourseMaterialDTO> getContenusPourClasse(Integer idClasse) {
        // 1. Récupérer toutes les matières (Ressources) de la classe
        List<Ressources> matieres = ressourcesRepository.findByClasseId(idClasse);

        return matieres.stream().map(matiere -> {
            CourseMaterialDTO mDto = new CourseMaterialDTO();
            mDto.setIdRessource(matiere.getIdRessources());
            mDto.setTitre(matiere.getTitre());
            mDto.setDescription(cleanXamlToText(matiere.getDescription()));

            // 2. Récupérer TOUS les dossiers et fichiers de cette matière
            List<DossierRessource> tousDossiers = dossierRepository.findByRessource_IdRessources(matiere.getIdRessources());
            List<FichierRessource> tousFichiers = fichierRepository.findByRessource_IdRessources(matiere.getIdRessources());

            // 3. Mapper les dossiers avec leurs fichiers (Children)
            List<CourseResourceDTO> resources = tousDossiers.stream()
                    .filter(d -> d.getParent() == null) // Uniquement les dossiers racines
                    .map(d -> mapDossierToResource(d, tousFichiers))
                    .collect(Collectors.toList());

            // 4. Ajouter les fichiers qui n'ont pas de dossier (racines physiques)
            List<CourseResourceDTO> fichiersRacines = tousFichiers.stream()
                    .filter(f -> f.getDossier() == null)
                    .map(this::mapFichierToResource)
                    .collect(Collectors.toList());

            resources.addAll(fichiersRacines);
            mDto.setResources(resources);

            return mDto;
        }).collect(Collectors.toList());
    }

    private CourseResourceDTO mapDossierToResource(DossierRessource d, List<FichierRessource> tousFichiers) {
        CourseResourceDTO dto = new CourseResourceDTO();
        dto.setIdDossier(d.getIdDossier());
        dto.setNom(d.getNom());
        dto.setFolder(true);

        // On filtre les fichiers appartenant à ce dossier
        dto.setFichiers(tousFichiers.stream()
                .filter(f -> f.getDossier() != null && f.getDossier().getIdDossier().equals(d.getIdDossier()))
                .map(this::mapFichierToResource)
                .collect(Collectors.toList()));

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

    private String cleanXamlToText(String xaml) {
        if (xaml == null || !xaml.contains("<")) return xaml;

        try {
            // 1. On extrait le contenu des balises <Run ...>Texte</Run>
            // La regex cherche ce qui est entre les balises Run en ignorant les attributs
            String result = xaml.replaceAll("(?i)<Run[^>]*>(.*?)</Run>", "$1");

            // 2. On remplace les balises de paragraphe par des retours à la ligne
            result = result.replaceAll("(?i)<Paragraph[^>]*>", "");
            result = result.replaceAll("(?i)</Paragraph>", "\n");

            // 3. On supprime toutes les autres balises XML restantes (Section, Span, etc.)
            result = result.replaceAll("<[^>]*>", "");

            // 4. On nettoie les entités XML (ex: &amp; -> &) et les espaces en trop
            return result.replace("&amp;", "&")
                    .replace("&lt;", "<")
                    .replace("&gt;", ">")
                    .trim();
        } catch (Exception e) {
            return "Erreur de formatage de description";
        }
    }
}
