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

    private String titre;
    private Double coefficient;

    @ManyToOne
    @JoinColumn(name = "id_etablissement")
    private Etablissement etablissement;

    @ManyToMany
    @JoinTable(
            name = "ressource_profs",
            joinColumns = @JoinColumn(name = "id_ressource"),
            inverseJoinColumns = @JoinColumn(name = "id_prof")
    )
    private List<Prof> professeurs;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "id_ressource")
    private List<ContenuCours> contenus;

    @OneToMany(mappedBy = "ressource")
    @JsonIgnore
    private List<Evalue> evaluations;
}