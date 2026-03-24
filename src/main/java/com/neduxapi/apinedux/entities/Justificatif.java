package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "justificatif")
@Getter @Setter
public class Justificatif {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idJustificatif;

    private String description;

    @Column(length = 50)
    private String statut;

    private LocalDate dateDepot;
    private LocalDate dateValidation;
    private String urlDocument;

    @ManyToOne
    @JoinColumn(name = "id_admin")
    private Admin admin;

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;

    // CORRECTION : On RETIRE le cascade = CascadeType.ALL
    // On peut utiliser PERSIST/MERGE si besoin, mais surtout pas REMOVE.
    // Le plus simple et sûr ici est de ne mettre aucune cascade.
    @OneToMany(mappedBy = "justificatif")
    @JsonIgnore
    private List<Assiduite> absences;

    @OneToMany(mappedBy = "justificatif")
    @JsonIgnore
    private List<Retard> retards;
}