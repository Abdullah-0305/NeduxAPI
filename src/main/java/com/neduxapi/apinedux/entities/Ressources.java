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

    @ManyToMany(mappedBy = "ressources") // Le nom exact dans ton entité Prof
    @JsonIgnore
    private List<Prof> professeurs;

    // Déjà présent dans ton code
    @OneToMany(mappedBy = "ressource", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DossierRessource> dossiers;

    // --- AJOUTER CECI ---
    // On ajoute la liste des cours pour permettre la suppression en cascade
    @JsonIgnore // Important pour éviter les boucles infinies JSON
    @OneToMany(mappedBy = "ressource", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cours> cours;
}