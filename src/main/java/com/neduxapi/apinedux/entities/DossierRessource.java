package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "dossiers_ressources")
@Getter
@Setter
public class DossierRessource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDossier;

    private String nom;
    private String path; // Chemin physique/logique sur le serveur

    @ManyToOne
    @JoinColumn(name = "id_parent")
    private DossierRessource parent;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DossierRessource> sousDossiers;

    @ManyToOne
    @JoinColumn(name = "id_ressource")
    private Ressources ressource;

    @OneToMany(mappedBy = "dossier", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FichierRessource> fichiers;
}
