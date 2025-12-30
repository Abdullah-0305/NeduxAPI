package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "filiere")
@Getter @Setter
public class Filiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idFiliere;

    @Column(name = "nom_filiere", length = 50)
    private String nomFiliere;

    @Column(name = "code_filiere", length = 50)
    private String codeFiliere;

    private String description;

    @ManyToMany
    @JoinTable(
            name = "alliene",
            joinColumns = @JoinColumn(name = "id_filiere"),
            inverseJoinColumns = @JoinColumn(name = "id_classe")
    )
    private List<Classe> classes;

    @ManyToMany
    @JoinTable(
            name = "contient",
            joinColumns = @JoinColumn(name = "id_filiere"),
            inverseJoinColumns = @JoinColumn(name = "id_ressources")
    )
    private List<Ressources> ressources;
}