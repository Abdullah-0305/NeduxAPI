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
    private String codeEtablissement; // Le "Nexus" pour l'inscription

    private String nomEtablissement;
    private String adresse;
    private String ville;
    private String telephone;

    // Les utilisateurs rattachés (Admins, Profs, Etudiants)
    @OneToMany(mappedBy = "etablissement")
    @JsonIgnore
    private List<Utilisateur> utilisateurs;

    // Les clubs/associations de l'école
    @OneToMany(mappedBy = "etablissement")
    @JsonIgnore
    private List<ClubAsso> clubs;
}