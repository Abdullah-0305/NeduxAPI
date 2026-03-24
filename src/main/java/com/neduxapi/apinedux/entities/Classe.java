package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "classes")
@Getter @Setter
public class Classe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idClasse;

    @Column(nullable = false)
    private String nomClasse;

    private String niveau;

    @ManyToOne
    @JoinColumn(name = "id_etablissement", nullable = false)
    private Etablissement etablissement;

    @ManyToOne
    @JoinColumn(name = "id_annee", nullable = false)
    private Annee annee;

    @ManyToMany
    @JoinTable(
            name = "classe_ressources",
            joinColumns = @JoinColumn(name = "id_classe"),
            inverseJoinColumns = @JoinColumn(name = "id_ressource")
    )
    private List<Ressources> ressources = new java.util.ArrayList<>();

    // CORRECTION : Permet de voir les devoirs liés pour la rupture ManyToMany si besoin
    @ManyToMany(mappedBy = "classes")
    @JsonIgnore
    private List<Devoir> devoirs;

    // CORRECTION : Set à null (ou supprime) les étudiants si la classe est détruite
    @OneToMany(mappedBy = "classe")
    @JsonIgnore
    private List<Etudiant> etudiants;

    // CORRECTION : Cascade ajoutée
    @OneToMany(mappedBy = "classe", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Cours> cours;

    @OneToMany(mappedBy = "classe", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Notes> notes;
}