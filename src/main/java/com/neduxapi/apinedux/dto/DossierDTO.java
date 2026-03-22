package com.neduxapi.apinedux.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DossierDTO {
    private Integer idDossier;
    private String nom;
    private Integer idParent;
    private Integer idRessource;
    private String path;
    private List<DossierDTO> sousDossiers = new ArrayList<>();
    private List<FichierDTO> fichiers = new ArrayList<>();
}