package com.neduxapi.apinedux.dto;

import lombok.Data;
import java.util.List;

@Data
public class AssiduiteRequestDTO {
    private Integer idEtudiant;
    private Integer idClasse;
    private String dateDebut; // Format "yyyy-MM-dd HH:mm"
    private String dateFin;   // Format "yyyy-MM-dd HH:mm"
    private String statut;    // "Non justifiée", "En attente", "Justifiée"
    private String motif;
}