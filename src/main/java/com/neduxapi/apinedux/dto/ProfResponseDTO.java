package com.neduxapi.apinedux.dto;

import java.util.List;

public record ProfResponseDTO(
        Integer idUtilisateur,
        String nom,
        String prenom,
        String mail,
        String telephone,
        String specialite,
        String nomUtilisateur,
        String adresse,
        // Les deux variables cruciales :
        List<String> nomsRessources, // Pour la colonne du tableau
        List<Integer> idsRessources  // Pour savoir quelles cases cocher dans l'update
) {}