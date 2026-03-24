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

    // CORRECTION : Les justificatifs contrôlent maintenant la cascade
    @OneToMany(mappedBy = "justificatif", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Assiduite> absences;

    @OneToMany(mappedBy = "justificatif", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Retard> retards;
}