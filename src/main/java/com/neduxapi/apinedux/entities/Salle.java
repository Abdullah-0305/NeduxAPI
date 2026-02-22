package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "salle")
@Getter @Setter
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSalle;

    @Column(name = "numero_salle", length = 50, nullable = false)
    private String numeroSalle; // ex: "Salle 201"

    @Column(name = "type_salle", length = 50)
    private String typeSalle; // ex: "Amphi", "TP Informatique"

    // AJOUT : Capacité pour aider l'admin à planifier les cours
    private Integer capacite;

    // Lien inverse vers les cours pour la cohérence JPA
    @OneToMany(mappedBy = "salle")
    @JsonIgnore
    private List<Cours> cours;
}