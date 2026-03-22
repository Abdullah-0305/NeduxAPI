package com.neduxapi.apinedux.dto;

import lombok.Data;

@Data
public class NoteItemDTO {
    private int idNote;
    private int idControle;
    private int idEtudiant;
    private String nomEtudiant;
    private Double valeur; // Utilise Double (objet) pour accepter le null
}
