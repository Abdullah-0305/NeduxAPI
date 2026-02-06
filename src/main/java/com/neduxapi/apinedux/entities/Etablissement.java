package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "etablissements")
@Getter @Setter
public class Etablissement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEtablissement;

    @Column(unique = true, nullable = false)
    private String codeEtablissement; // Le "Nexus" pour l'inscription

    private String nomEtablissement;
    private String adresse;
    private String ville;
    private String telephone;

    // --- RELATIONS CLÉS POUR LE PROJET ---

    // Un établissement regroupe plusieurs filières (Informatique, GEA, etc.)
    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL)
    private List<Filiere> filieres;

    // Les utilisateurs rattachés (Admins, Profs, Etudiants)
    @OneToMany(mappedBy = "etablissement")
    private List<Utilisateur> utilisateurs;

    // Les clubs/associations de l'école
    @OneToMany(mappedBy = "etablissement")
    private List<ClubAsso> clubs;
}