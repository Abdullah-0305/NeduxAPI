package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "justificatif")
@Getter @Setter
public class Justificatif {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idJustificatif;

    private String description; // Ex: "Certificat médical pour grippe"

    @Column(length = 50)
    private String statut; // "EN_ATTENTE", "VALIDE", "REFUSE"

    private LocalDate dateDepot;

    private LocalDate dateValidation;

    // AJOUT : URL du document (photo ou PDF) indispensable pour la vérification
    private String urlDocument;

    @ManyToOne
    @JoinColumn(name = "id_admin")
    private Admin admin; // L'admin qui a traité la demande

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant; // L'étudiant qui a déposé le justificatif

    // Lien inverse vers les absences liées à ce document
    @OneToMany(mappedBy = "justificatif")
    @JsonIgnore
    private List<Assiduite> absences;
}