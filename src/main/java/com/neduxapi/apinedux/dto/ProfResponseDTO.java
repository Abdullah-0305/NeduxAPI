package com.neduxapi.apinedux.dto;

import java.util.List;

public record ProfResponseDTO(
        Integer idUtilisateur,
        String nom,
        String prenom,
        String mail,
        String telephone,
        String specialite,
        String adresse,
        String nomsRessources // La chaîne "Java, PHP, SQL"
) {}