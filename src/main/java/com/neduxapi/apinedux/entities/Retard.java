package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "retards")
@Getter @Setter
public class Retard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idRetard;

    private LocalDateTime dateHeurePrevue; // Heure où le cours commençait
    private LocalDateTime dateHeureArrivee; // Heure réelle d'arrivée de l'élève

    @Column(length = 50)
    private String statut; // "Justifié", "Non justifié", "En attente"

    private String motif;

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_justificatif")
    private Justificatif justificatif;
}