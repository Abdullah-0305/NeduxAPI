package com.neduxapi.apinedux.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    private String nom;
    private String prenom;
    private String nomUtilisateur;
    private String mail;
    private String codeEtablissement;
    private String motDePasse;
    private String role; // "ETUDIANT", "PROF", ou "ADMIN"
}
