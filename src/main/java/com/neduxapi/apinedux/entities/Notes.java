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
    private Integer idNote;

    private String nomDevoir;
    private Double coefficient;
    private Double noteMax;
    private LocalDate dateSaisie;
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