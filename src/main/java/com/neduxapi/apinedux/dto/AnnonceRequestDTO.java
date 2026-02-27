package com.neduxapi.apinedux.dto;

import java.time.LocalDateTime;

public record AnnonceRequestDTO(
        String titre,
        String contenu,
        LocalDateTime dateExpiration,
        String priorite,
        String cible, // "TOUS", "id_classe", etc.
        Integer idAuteur, // ID de l'admin ou du prof qui crée
        String typeAuteur, // "ADMIN" ou "PROF" pour savoir quel service appeler
        Integer idEtablissement
) {}