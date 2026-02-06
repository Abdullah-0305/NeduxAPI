package com.neduxapi.apinedux.entities;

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

    @Column(name = "nom_classe", length = 50)
    private String nomClasse;

    @Column(length = 50)
    private String niveau;

    private Integer effectif;

    // Table de liaison ClasseAnnee du MLD
    @ManyToMany
    @JoinTable(
            name = "classe_annee",
            joinColumns = @JoinColumn(name = "id_classe"),
            inverseJoinColumns = @JoinColumn(name = "id_annee")
    )
    private List<Annee> annees;

    // Lien inverse vers les étudiants
    @OneToMany(mappedBy = "classe")
    private List<Etudiant> etudiants;

    @ManyToMany
    @JoinTable(
            name = "dispense",
            joinColumns = @JoinColumn(name = "id_classe"),
            inverseJoinColumns = @JoinColumn(name = "id_cours")
    )
    private List<Cours> cours;

    @ManyToOne
    @JoinColumn(name = "id_filiere") // Clé étrangère dans la table classes
    private Filiere filiere;
}