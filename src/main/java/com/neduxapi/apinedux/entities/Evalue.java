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

    // La valeur de la note (ex: 15.5)
    private Double note;

    // Pourcentage ou poids de cette évaluation précise (ex: un DS compte plus qu'un DM)
    private Double coefficient;

    private LocalDate dateEvaluation;

    // Utile pour le découpage des bulletins
    private Integer semestre;

    @ManyToOne
    @JoinColumn(name = "id_ressources")
    private Ressources ressource;

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;
}