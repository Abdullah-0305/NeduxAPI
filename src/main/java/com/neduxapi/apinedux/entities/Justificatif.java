package com.neduxapi.apinedux.entities;

import com.neduxapi.apinedux.entities.Admin;
import com.neduxapi.apinedux.entities.Etudiant;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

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

    private String dateValidation;

    @ManyToOne
    @JoinColumn(name = "id_admin")
    private Admin admin;

    @ManyToOne
    @JoinColumn(name = "id_utilisateur_etudiant")
    private Etudiant etudiant;
}