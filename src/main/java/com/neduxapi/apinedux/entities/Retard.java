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

    private LocalDateTime dateHeurePrevue;
    private LocalDateTime dateHeureArrivee;

    @Column(length = 50)
    private String statut;

    private String motif;

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;

    // CORRECTION : Même chose, on retire la cascade ici
    @ManyToOne
    @JoinColumn(name = "id_justificatif")
    private Justificatif justificatif;
}