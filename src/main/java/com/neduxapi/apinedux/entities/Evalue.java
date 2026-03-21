package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "evaluations")
@Getter @Setter
public class Evalue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEvalue;

    private String appreciation;
    private Double note;
    private Double coefficient; // Coeff spécifique si besoin (souvent hérité de Notes)
    private LocalDate dateEvaluation;
    private Integer semestre;

    @ManyToOne
    @JoinColumn(name = "id_ressources")
    private Ressources ressource;

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "id_note_generale")
    private Notes notesGenerale;
}