package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "club_asso")
@Getter @Setter
public class ClubAsso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idClub;

    private String nomClub;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String theme; // ex: "Volley Ball", "Photo"

    private LocalDate dateCreation;
    private Boolean actif;

    @ManyToOne
    @JoinColumn(name = "id_admin")
    private Admin createur; // L'admin qui a validé la création

    @ManyToOne
    @JoinColumn(name = "id_etablissement")
    private Etablissement etablissement;

    // Lien vers les membres du club (via la table de liaison Compose)
    @OneToMany(mappedBy = "club")
    @JsonIgnore
    private List<Compose> membres;
}