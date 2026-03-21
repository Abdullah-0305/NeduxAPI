package com.neduxapi.apinedux.dto;

// Petit DTO interne pour les contenus
public record ContenuResponseDTO(
        Integer idContenu,
        String titre,
        String texte,
        String urlFichier
) {}
