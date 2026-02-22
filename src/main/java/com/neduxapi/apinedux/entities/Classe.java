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
    private String nomClasse; // ex: "2ème année Groupe A"

    private String niveau;

    @ManyToOne
    @JoinColumn(name = "id_etablissement", nullable = false)
    private Etablissement etablissement;

    @ManyToOne
    @JoinColumn(name = "id_annee", nullable = false)
    private Annee annee;

    // Lien vers les étudiants pour la gestion des élèves
    @OneToMany(mappedBy = "classe")
    @JsonIgnore
    private List<Etudiant> etudiants;

    // AJOUT : Lien vers les cours pour générer l'emploi du temps par classe
    @OneToMany(mappedBy = "classe")
    @JsonIgnore
    private List<Cours> cours;
}