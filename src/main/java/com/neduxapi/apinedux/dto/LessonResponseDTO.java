package com.neduxapi.apinedux.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class LessonResponseDTO {
    private Integer idCours;
    private String matiere;    // Titre de la ressource
    private String enseignant; // Nom + Prénom
    private String salle;      // Numéro de salle

    // On garde les IDs au cas où le Front en a besoin pour ré-ouvrir un formulaire
    private Integer idMatiere;
    private Integer idEnseignant;
    private Integer idSalle;

    private LocalDateTime date;
    private String startTime;
    private String endTime;

    private List<Integer> idClasses;
    private List<String> classes;

    private String note;
    private String urlFichier;
}