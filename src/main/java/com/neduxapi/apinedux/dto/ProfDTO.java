package com.neduxapi.apinedux.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter @Setter
public class ProfDTO {
    private String nom;
    private String prenom;
    private String mail;
    private String nomUtilisateur;
    private String motDePasse; // Correspond à ton mdpProvisoire
    private String adresse;
    private String telephone;
    private String specialite;
    private String mdp;
    private List<Integer> idsRessources; // Liste des IDs des matières qu'il enseigne
}