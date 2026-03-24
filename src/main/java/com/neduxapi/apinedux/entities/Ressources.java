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

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne
    @JoinColumn(name = "id_etablissement")
    private Etablissement etablissement;

    @ManyToMany(mappedBy = "ressources")
    @JsonIgnore
    private List<Prof> professeurs;

    // CORRECTION : Inverse du ManyToMany Classe
    @ManyToMany(mappedBy = "ressources")
    @JsonIgnore
    private List<Classe> classes;

    @OneToMany(mappedBy = "ressource", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DossierRessource> dossiers;

    @JsonIgnore
    @OneToMany(mappedBy = "ressource", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cours> cours;

    // CORRECTION : Supprimer une ressource supprime ses devoirs, notes et fichiers libres
    @OneToMany(mappedBy = "ressource", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Devoir> devoirs;

    @OneToMany(mappedBy = "ressource", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Notes> notes;

    @OneToMany(mappedBy = "ressource", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<FichierRessource> fichiers;
}