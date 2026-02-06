package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "compose")
@Getter @Setter
public class Compose {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_club", nullable = false)
    private ClubAsso club;

    @ManyToOne
    @JoinColumn(name = "id_etudiant", nullable = false)
    private Etudiant etudiant;

    private String role;

    private LocalDate dateAdhesion;

    // "EN_ATTENTE", "VALIDE", "REFUSE" pour gérer les demandes d'adhésion
    private String statut;
}