package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "assiduite")
@Getter @Setter
public class Assiduite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAssiduite;

    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;

    @Column(length = 50)
    private String statut;

    private String motif;

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "id_cours")
    private Cours cours;

    // CORRECTION EXTRÊME : Retrait du "cascade = CascadeType.ALL" ici !
    // Si tu supprimes une absence, tu ne dois PAS supprimer le document global lié.
    @ManyToOne
    @JoinColumn(name = "id_justificatif")
    private Justificatif justificatif;
}