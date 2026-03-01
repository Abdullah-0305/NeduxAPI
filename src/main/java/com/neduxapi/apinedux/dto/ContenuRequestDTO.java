package com.neduxapi.apinedux.dto;

public record ContenuRequestDTO(
        String titre,
        String texte,
        Integer idRessource
) {}