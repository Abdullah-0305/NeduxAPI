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

    // Utile pour l'affichage dans l'historique mobile
    private LocalDate dateAbsence;
    private LocalTime heureCours;

    // Statut : "PRESENT", "ABSENT", "RETARD"
    @Column(length = 50)
    private String status;

    // Boolean simple pour savoir si l'admin a validé
    private Boolean justifie;

    // Le motif saisi par l'étudiant lors de l'envoi
    private String motif;

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "id_cours")
    private Cours cours;

    // Lien vers le document déposé
    @ManyToOne
    @JoinColumn(name = "id_justificatif")
    private Justificatif justificatif;
}