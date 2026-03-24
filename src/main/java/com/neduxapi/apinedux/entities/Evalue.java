package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "evaluations")
@Getter @Setter
public class Evalue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEvalue;

    private Double note;

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "id_note_generale")
    private Notes notesGenerale;
}