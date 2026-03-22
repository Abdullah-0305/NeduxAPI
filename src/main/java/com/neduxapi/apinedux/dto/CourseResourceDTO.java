package com.neduxapi.apinedux.dto;

import lombok.Data;

import java.util.List;

@Data
public class CourseResourceDTO {
    private int idDossier; // Utilisé si isFolder est true
    private int idFichier; // Utilisé si isFolder est false
    private String nom;
    private boolean isFolder;
    private String type;
    private String url;
    private Long tailleOctets;
    private List<CourseResourceDTO> fichiers; // Pour les "children" du dossier
}
