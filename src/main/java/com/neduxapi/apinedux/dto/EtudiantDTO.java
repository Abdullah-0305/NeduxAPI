package com.neduxapi.apinedux.dto;

import lombok.Data;

@Data
public class EtudiantDTO {
    private Integer id; // Ajouté pour permettre le retour d'ID après sauvegarde
    private String nom;
    private String prenom;
    private String mail;
    private String motDePasse;
    private String nomUtilisateur;
    private String numeroEtudiant;
    private String telephone;
    private String adresse;
    private Integer idClasse;
    private String nomClasse;
    private Integer nombresAbsences;

    // On envoie l'objet classe complet (DTO) au lieu de simples strings
    private ClasseDTO classe;
}