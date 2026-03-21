package com.neduxapi.apinedux.dto;

import lombok.Data;

@Data
public class EtudiantDTO {
    private String nom;
    private String prenom;
    private String mail;
    private String motDePasse;
    private String nomUtilisateur; // Souvent identique au mail
    private String numeroEtudiant;
    private String telephone;
    private String adresse;
    private Integer idClasse;
}