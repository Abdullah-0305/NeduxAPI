package com.neduxapi.apinedux.entities;

import com.neduxapi.apinedux.entities.Utilisateur;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "prof")
@PrimaryKeyJoinColumn(name = "id_utilisateur")
@DiscriminatorValue("PROF")
@Getter @Setter
public class Prof extends Utilisateur {

    // On garde la spécialité comme champ spécifique
    @Column(length = 50)
    private String specialite;

    @ManyToMany
    @JoinTable(
            name = "enseigne",
            joinColumns = @JoinColumn(name = "id_utilisateur_prof"),
            inverseJoinColumns = @JoinColumn(name = "id_ressources")
    )
    private List<Ressources> ressources;
}