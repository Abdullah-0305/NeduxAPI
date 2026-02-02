package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "club_asso")
@Getter @Setter
public class ClubAsso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idClub;
    private String nomClub;
    private String description;
    private String type;
    private LocalDate dateCreation;
    private Boolean actif;

    @ManyToOne
    @JoinColumn(name = "id_utilisateur_admin")
    private Admin createur; // L'admin qui a créé le club
}

