package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "salle")
@Getter @Setter
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSalle;

    @Column(name = "numero_salle", length = 50)
    private String numeroSalle;

    @Column(name = "type_salle", length = 50)
    private String typeSalle;
}