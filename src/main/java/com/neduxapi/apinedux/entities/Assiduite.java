package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "assiduite")
@Getter @Setter
public class Assiduite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAssiduite;

    // Remplacent dateAbsence et heureCours pour plus de précision (début et fin du cours manqué)
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;

    // Statut synchronisé avec ton Switch C# : "Justifiée", "Non justifiée", "En attente"
    @Column(length = 50)
    private String statut;

    // Pour l'historique mobile
    private String motif;

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;

    // Le cours concerné
    @ManyToOne
    @JoinColumn(name = "id_cours")
    private Cours cours;

    // Document de preuve (si "Justifiée")
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_justificatif")
    private Justificatif justificatif;
}