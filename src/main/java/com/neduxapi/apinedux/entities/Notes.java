package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "notes")
@Getter @Setter
public class Notes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idNote; // Correspond à idControle dans ton front

    private String nomDevoir;      // "titre" dans le front
    private Double coefficient;    // Coeff du devoir
    private Double noteMax;        // "noteSur" (ex: 20)
    private LocalDate dateSaisie;  // Date du devoir
    private String appreciation;

    @ManyToOne
    @JoinColumn(name = "id_ressource")
    private Ressources ressource;

    @ManyToOne
    @JoinColumn(name = "id_classe")
    private Classe classe;

    @OneToMany(mappedBy = "notesGenerale", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Evalue> evaluationsEtudiants;
}