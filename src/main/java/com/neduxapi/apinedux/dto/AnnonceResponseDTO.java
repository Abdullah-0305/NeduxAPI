package com.neduxapi.apinedux.dto;

import java.time.LocalDateTime;

public record AnnonceResponseDTO(
        Integer idAnnonce,
        String title,           // Correspond à Title en C#
        String content,         // Correspond à Content en C#
        String sender,          // "M. Martin" ou "Administration"
        LocalDateTime date,      // Correspond à Date en C#
        String targetAudience,  // "Élèves", "Tout le monde", etc.
        String priorite,
        boolean isRead          // Utile pour ton indicateur visuel (cyan ou gris)
) {}