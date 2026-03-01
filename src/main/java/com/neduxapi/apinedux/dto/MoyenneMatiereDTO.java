package com.neduxapi.apinedux.dto;

import java.util.List;

public record MoyenneMatiereDTO(
        String nomMatiere,
        Double moyenneMatiere, // Calculée par le serveur : (Note * Coeff) / Somme Coeffs
        Double coeffMatiere,   // Le coefficient de la ressource
        List<NoteMobileDTO> notes // La liste des notes de cette matière
) {}