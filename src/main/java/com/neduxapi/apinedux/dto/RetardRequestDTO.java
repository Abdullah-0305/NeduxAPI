package com.neduxapi.apinedux.dto;

// RetardRequestDTO.java
public record RetardRequestDTO(
        Integer idEtudiant,
        String dateHeurePrevue, // "yyyy-MM-dd HH:mm"
        String dateHeureArrivee,
        String statut,
        String motif
) {}