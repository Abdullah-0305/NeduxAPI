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
    private String numeroSalle;

    @Column(name = "type_salle", length = 50)
    private String typeSalle;

    private Integer capacite;

    // CORRECTION : Cascade ajoutée pour éviter les erreurs FK si on détruit la salle
    @OneToMany(mappedBy = "salle", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Cours> cours;
}