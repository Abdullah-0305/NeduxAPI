package com.neduxapi.apinedux.dto;

import java.util.List;

public record RessourceResponseDTO(
        Integer idRessource,
        String titre,
        Double coefficient,
        List<String> nomsProfesseurs, // Juste les noms pour l'affichage simple
        List<ContenuResponseDTO> supportsCours
) {}

