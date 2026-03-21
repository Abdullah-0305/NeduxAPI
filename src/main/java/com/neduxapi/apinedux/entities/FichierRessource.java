package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "fichiers_ressources")
@Getter
@Setter
public class FichierRessource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idFichier;

    private String nom;
    private String url;
    private String type;
    private Long tailleOctets;
    private String path;

    @ManyToOne
    @JoinColumn(name = "id_dossier")
    private DossierRessource dossier;

    @ManyToOne
    @JoinColumn(name = "id_ressource")
    private Ressources ressource;
}