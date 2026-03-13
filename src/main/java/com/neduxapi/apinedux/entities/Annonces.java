package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "annonces")
@Getter @Setter
public class Annonces {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAnnonce;

    private String titre;

    @Column(columnDefinition = "TEXT")
    private String contenu;

    private LocalDateTime datePublication = LocalDateTime.now();

    // Cible : "TOUT_LE_MONDE", "PROFESSEURS", "ELEVES"
    private String cible;

    @ManyToOne
    @JoinColumn(name = "id_expediteur")
    private Utilisateur expediteur;

    @ManyToOne
    @JoinColumn(name = "id_etablissement")
    private Etablissement etablissement;

    // Relation pour gérer le "Lu" par utilisateur
    @OneToMany(mappedBy = "annonce", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<AnnonceVue> lectures;
}