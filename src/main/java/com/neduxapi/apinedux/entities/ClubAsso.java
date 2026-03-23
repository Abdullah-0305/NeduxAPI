package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "club_asso")
@Getter @Setter
public class ClubAsso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idClub;

    @Column(nullable = false)
    private String nomClub;

    @Column(columnDefinition = "TEXT")
    private String description;

    // CHANGEMENT ICI : Liaison avec l'entité Etudiant
    @ManyToOne
    @JoinColumn(name = "id_responsable")
    private Etudiant responsable;

    private String schedule;
    private String location;
    private String iconName;
    private String gradientStart;
    private String gradientEnd;

    private String approvalStatus = "PENDING";

    @Column(columnDefinition = "TEXT")
    private String motivation;

    @Column(columnDefinition = "TEXT")
    private String reasonRejection;

    private Boolean estPublic = true;

    @ManyToOne
    @JoinColumn(name = "id_etablissement")
    private Etablissement etablissement;

    @OneToMany(mappedBy = "club", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Compose> membres;
}