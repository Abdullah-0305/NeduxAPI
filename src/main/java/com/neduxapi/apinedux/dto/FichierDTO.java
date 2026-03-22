package com.neduxapi.apinedux.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FichierDTO {
    private Integer idFichier;
    private String nom;
    private String url;
    private String type;
    private Integer idDossier;
    private Integer idRessource;
    private String path;
    private Long tailleOctets;
}