package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "filieres")
@Getter @Setter
public class Filiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idFiliere;

    @Column(nullable = false)
    private String nomFiliere; // ex: "Génie Informatique"

    @ManyToOne
    @JoinColumn(name = "id_etablissement", nullable = false)
    private Etablissement etablissement;

    // Lien avec les administrateurs (secrétaires) qui gèrent cette filière
    @OneToMany(mappedBy = "filiere")
    private List<SOccupe> adminResponsables;

    // Les classes (groupes) rattachées à ce parcours
    @OneToMany(mappedBy = "filiere", cascade = CascadeType.ALL)
    private List<Classe> classes;

    // AJOUT : Les ressources (matières/modules) spécifiques à cette filière
    @OneToMany(mappedBy = "filiere")
    private List<Ressources> ressources;
}