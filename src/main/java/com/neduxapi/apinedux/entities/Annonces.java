package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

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

    // Utilisation de LocalDateTime pour un tri précis sur le fil d'actualité
    private LocalDateTime datePublication;
    private LocalDateTime dateExpiration;

    private String priorite; // ex: "Haute", "Normale"

    // "cible" peut être un ID de classe, de filière ou "TOUS"
    private String cible;

    @ManyToOne
    @JoinColumn(name = "id_admin")
    @JsonIgnore
    private Admin admin; // Pour les annonces administratives

    @ManyToOne
    @JoinColumn(name = "id_prof")
    @JsonIgnore
    private Prof prof; // Les profs peuvent aussi communiquer avec leurs classes

    @ManyToOne
    @JoinColumn(name = "id_etablissement")
    @JsonIgnore
    private Etablissement etablissement; // Lien racine pour NEDUX
}