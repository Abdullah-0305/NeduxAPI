package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "ressources")
@Getter @Setter
public class Ressources {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idRessources;

    @Column(length = 100, nullable = false)
    private String titre; // ex: "Programmation Java Avancée"

    @Column(columnDefinition = "TEXT")
    private String description;

    // AJOUT : Indispensable pour le calcul des moyennes
    private Double coefficient;

    // AJOUT : Lien avec la filière comme demandé dans le cahier des charges
    @ManyToOne
    @JoinColumn(name = "id_etablissement")
    private Etablissement etablissement;

    // Lien inverse vers les cours (EDT)
    @OneToMany(mappedBy = "ressource")
    @JsonIgnore
    private List<Cours> cours;

    // Lien inverse vers les notes des étudiants
    @OneToMany(mappedBy = "ressource")
    @JsonIgnore
    private List<Evalue> evaluations;
}