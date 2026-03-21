package com.neduxapi.apinedux.dto;

// RetardResponseDTO.java
public record RetardResponseDTO(
        Integer idRetard,
        String nomEtudiant,
        String nomClasse,
        String dateHeurePrevue,
        String dateHeureArrivee,
        Integer minutesRetard, // Pratique pour l'affichage WPF
        String statut,
        String motif,
        String urlJustificatif
) {}
