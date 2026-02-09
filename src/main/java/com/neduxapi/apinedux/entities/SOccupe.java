package com.neduxapi.apinedux.entities;

import java.time.LocalDateTime; // Utilisation de LocalDateTime pour plus de précision
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "s_occupe")
@Getter @Setter
public class SOccupe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_admin", nullable = false)
    private Admin admin; // Le secrétaire concerné

    @ManyToOne
    @JoinColumn(name = "id_etablissement", nullable = false)
    private Etablissement etablissement; // La filière qu'il gère

    private String typeAction; // ex: "ATTRIBUTION_DROITS", "MODIF_EDT", "CREATION_RESSOURCE"

    private LocalDateTime dateAction; // Pour savoir exactement quand l'action a eu lieu

    @Column(columnDefinition = "TEXT")
    private String description; // Détails de l'action pour l'audit
}