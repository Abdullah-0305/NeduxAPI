package com.neduxapi.apinedux.dto;

import java.util.List;

public record RessourceRequestDTO(
        String titre,
        Double coefficient,
        Integer idEtablissement,
        List<Integer> idsProfesseurs // Liste des IDs des profs à lier à cette matière
) {}