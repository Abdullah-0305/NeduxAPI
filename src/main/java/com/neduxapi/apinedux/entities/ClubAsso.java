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

    private String nomClub;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String responsable; // Le nom du Manager (Manager dans le C#)

    private String imagePath; // URL de l'image du club

    private Boolean estPublic = true; // Map vers IsPublic (estPublic dans le JSON)

    @ManyToOne
    @JoinColumn(name = "id_etablissement")
    private Etablissement etablissement;

    @OneToMany(mappedBy = "club", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Compose> membres;
}