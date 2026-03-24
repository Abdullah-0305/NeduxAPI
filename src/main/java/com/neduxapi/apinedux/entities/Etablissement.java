package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "etablissement")
@Getter @Setter
public class Etablissement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEtablissement;

    @Column(unique = true, nullable = false)
    private String codeEtablissement;

    private String nomEtablissement;
    private String adresse;
    private String ville;
    private String telephone;

    // CORRECTION : Ajout de TOUS les CascadeType.ALL pour pouvoir clean un établissement
    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Utilisateur> utilisateurs;

    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<ClubAsso> clubs;

    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Classe> classes;

    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Ressources> ressources;

    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Evenement> evenements;
}