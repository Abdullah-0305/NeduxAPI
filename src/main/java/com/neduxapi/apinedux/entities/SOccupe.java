package com.neduxapi.apinedux.entities;

import java.time.LocalDate;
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
    @JoinColumn(name = "id_utilisateur_admin")
    private Admin admin;

    @ManyToOne
    @JoinColumn(name = "id_filiere")
    private Filiere filiere;

    private String typeAction;
    private LocalDate dateAction;
    private String description;
}
