package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "cours")
@Getter @Setter
public class Cours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCours;

    private LocalDate jourSemaine; // La date précise du cours
    private LocalTime heureDebut;
    private LocalTime heureFin;

    private String note;
    private String fichier;

    // --- RELATIONS ESSENTIELLES POUR NEDUX ---

    @ManyToOne
    @JoinColumn(name = "id_salle")
    private Salle salle; // Lieu du cours

    @ManyToOne
    @JoinColumn(name = "id_ressources")
    private Ressources ressource; // La matière enseignée

    @ManyToOne
    @JoinColumn(name = "id_prof")
    private Prof prof; // L'enseignant qui donne le cours

    @ManyToOne
    @JoinColumn(name = "id_classe")
    private Classe classe; // La classe qui suit le cours

    // Lien inverse pour l'appel (Assiduité)
    @OneToMany(mappedBy = "cours", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Assiduite> appels;
}