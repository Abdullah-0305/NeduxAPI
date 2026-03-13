package com.neduxapi.apinedux.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AbsenceResponseDTO {

    private Integer idAbsence;      // Map vers "idAbsence"
    private String nomEtudiant;     // Map vers "nomEtudiant"
    private String nomClasse;       // Map vers "nomClasse"
    private String dateDebut;       // Map vers "dateDebut"
    private String dateFin;         // Map vers "dateFin"
    private String statut;          // Map vers "statut" (Justifiée, Non justifiée, etc.)
    private String motif;
    private String urlJustificatif;
}