package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "enseignants") // Plus explicite pour le panel admin
@PrimaryKeyJoinColumn(name = "id_utilisateur")
@Getter @Setter
@NoArgsConstructor
public class Prof extends Utilisateur {

    private String specialite;

    // Correction : mappedBy doit pointer vers l'attribut 'prof' dans l'entité Cours
    @OneToMany(mappedBy = "prof")
    @JsonIgnore
    private List<Cours> coursDonnes;
}