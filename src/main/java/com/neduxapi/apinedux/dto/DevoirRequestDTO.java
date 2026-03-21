package com.neduxapi.apinedux.dto;

import java.time.LocalDateTime;
import java.util.List;

public record DevoirRequestDTO(
        String titre,
        String description,
        LocalDateTime dateRendu,
        Integer idRessource,
        Integer idProf,
        List<Integer> idsClasses
) {}