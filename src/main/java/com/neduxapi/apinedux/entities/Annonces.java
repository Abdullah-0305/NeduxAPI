package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "annonces")
@Getter @Setter
public class Annonces {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAnnonce;
    private String titre;
    private String contenu;
    private LocalDate datePublication;
    private LocalDate dateExpiration;
    private String priorite;
    private String cible;

    @ManyToOne
    @JoinColumn(name = "id_utilisateur_admin")
    private Admin admin;

    @ManyToOne
    @JoinColumn(name = "id_utilisateur_prof")
    private Prof prof;
}
