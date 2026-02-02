package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "cours")
@Getter @Setter
public class Cours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCours;

    private LocalDate jourSemaine;
    private LocalTime heureDebut;
    private LocalTime heureFin;

    @Column(name = "nom_cours", length = 50)
    private String nomCours;

    // Relation directe avec la Salle (Correction MLD)
    @ManyToOne
    @JoinColumn(name = "id_salle")
    private Salle salle;

    @ManyToOne
    @JoinColumn(name = "id_ressources")
    private Ressources ressource; // Un cours concerne une ressource précise
}