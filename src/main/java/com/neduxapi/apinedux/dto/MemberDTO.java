package com.neduxapi.apinedux.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemberDTO {
    private Integer idCompose;
    private Integer idEtudiant;
    private String nomEtudiant;
    private String prenomEtudiant;
    private String mailEtudiant;
    private String role;
    private String dateAdhesion;
    private String statut;
}