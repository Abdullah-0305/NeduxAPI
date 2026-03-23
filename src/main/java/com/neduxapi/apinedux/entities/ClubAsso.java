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

    private String responsable; // Nom/ID du Manager

    private String schedule;    // Emploi du temps (ex: "Lundi 18h")
    private String location;    // Lieu (ex: "Salle B202")

    private String iconName;     // Nom de l'icône Material
    private String gradientStart; // Code Couleur Hex (ex: "#FF0000")
    private String gradientEnd;   // Code Couleur Hex

    // Valeurs : APPROVED, PENDING, REJECTED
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