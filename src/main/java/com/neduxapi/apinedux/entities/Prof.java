package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "enseignants")
@PrimaryKeyJoinColumn(name = "id_utilisateur")
@DiscriminatorValue("PROF")
@Getter @Setter
@NoArgsConstructor
public class Prof extends Utilisateur {

    private String specialite;

    @ManyToMany
    @JoinTable(
            name = "prof_ressources",
            joinColumns = @JoinColumn(name = "id_prof"),
            inverseJoinColumns = @JoinColumn(name = "id_ressource")
    )
    private List<Ressources> ressources;

    @OneToMany(mappedBy = "prof", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Cours> coursDonnes;

    // CORRECTION : Cascade pour supprimer les devoirs créés si le prof est supprimé
    @OneToMany(mappedBy = "prof", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Devoir> devoirs;
}