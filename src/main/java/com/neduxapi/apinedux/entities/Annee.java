package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "annees")
@Getter @Setter
public class Annee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAnnee;

    @Column(name = "libelle_annee", length = 50, nullable = false)
    private String libelleAnnee;

    @Column(name = "est_active")
    private boolean estActive = false;

    // CORRECTION : Cascade ajoutée
    @OneToMany(mappedBy = "annee", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Classe> classes;
}