package com.neduxapi.apinedux.dto;

import java.time.LocalDateTime;
import java.util.List;

public record DevoirResponseDTO(
        Integer idDevoir,
        String titre,
        String description,
        String nomRessource,
        String nomProf,
        LocalDateTime dateRendu,
        List<String> nomsClasses
) {}
