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
    private String libelleAnnee; // ex: "2025-2026"

    @Column(name = "est_active")
    private boolean estActive = false; // Pour savoir quelle année charger par défaut

    // Lien inverse vers les classes pour la visibilité
    @OneToMany(mappedBy = "annee")
    @JsonIgnore
    private List<Classe> classes;
}