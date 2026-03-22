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
    private Integer idEvalue; // Correspond à idNote dans ton front

    private Double note;      // "valeur" (peut être null si pas saisie)

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "id_note_generale")
    private Notes notesGenerale; // Lien vers le contrôle (idControle)
}