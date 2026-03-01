package com.neduxapi.apinedux.dto;

import java.time.LocalDate;

// À utiliser quand le prof valide la note d'UN élève
public record SaisieNoteDTO(
        Integer idEtudiant,
        Integer idRessource,
        Integer semestre,

        // Infos pour l'entité 'Notes' (Le devoir)
        String nomDevoir,      // ex: "DS 1"
        String typeEvaluation, // ex: "Interro"
        Double noteMax,        // ex: 20.0
        Double coeffDevoir,    // ex: 1.0

        // Infos pour l'entité 'Evalue' (La note)
        Double noteObtenue,
        String appreciation
) {}