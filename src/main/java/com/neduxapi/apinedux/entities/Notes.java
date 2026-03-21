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

    private String typeEvaluation; // "DS", "TP"
    private String nomDevoir;      // Le nom saisi par le prof lors de l'ajout des notes
    private Double noteMax;        // ex: 20
    private LocalDate dateSaisie;
    private Double coefficient;    // Coeff du devoir

    @OneToMany(mappedBy = "notesGenerale") // On corrige le lien ici
    @JsonIgnore
    private List<Evalue> evaluationsEtudiants;
}