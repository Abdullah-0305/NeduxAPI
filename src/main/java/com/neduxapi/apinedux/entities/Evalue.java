package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "evalue")
@Getter @Setter
public class Evalue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; // ID technique pour faciliter la gestion JPA

    @ManyToOne
    @JoinColumn(name = "id_ressources")
    private Ressources ressource;

    @ManyToOne
    @JoinColumn(name = "id_note")
    private Notes note;

    @ManyToOne
    @JoinColumn(name = "id_utilisateur_etudiant")
    private Etudiant etudiant;

    private LocalDate dateEvaluation;
    private Integer trimestre;
}