package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "assiduite")
@Getter @Setter
public class Assiduite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAssiduite;

    private LocalDate dateAbsence;
    private LocalTime heureCours;

    @Column(length = 50)
    private String status;

    private Boolean justifie;
    private String motif;

    // Lien vers l'étudiant (ID Utilisateur)
    @ManyToOne
    @JoinColumn(name = "id_utilisateur_etudiant")
    private Etudiant etudiant;

    // Lien vers le cours concerné
    @ManyToOne
    @JoinColumn(name = "id_cours")
    private Cours cours;

    // Lien direct vers le justificatif (Correction MLD)
    @ManyToOne
    @JoinColumn(name = "id_justificatif")
    private Justificatif justificatif;
}