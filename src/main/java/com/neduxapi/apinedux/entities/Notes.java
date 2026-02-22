package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "notes")
@Getter @Setter
public class Notes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idNote;

    @Column(length = 50)
    private String typeEvaluation; // ex: "DS", "Interrogation", "TP"

    @Column(length = 100)
    private String nomDevoir; // ex: "DS de Java - Héritage"

    // Correction : Double pour autoriser les demi-points
    private Double noteMax; // ex: 20

    @Column(columnDefinition = "TEXT")
    private String appreciation; //

    private LocalDate dateSaisie;

    // Correction : Double pour les coefficients (ex: 1.5)
    private Double coefficient;

    // Lien inverse vers la table de liaison Evalue
    @OneToMany(mappedBy = "note")
    @JsonIgnore
    private List<Evalue> evaluationsEtudiants;
}