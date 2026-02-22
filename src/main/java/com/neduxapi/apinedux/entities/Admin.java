package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "admin")
@PrimaryKeyJoinColumn(name = "id_utilisateur")
@DiscriminatorValue("ADMIN")
@Getter @Setter
public class Admin extends Utilisateur {

    private String poste; // ex: "Secrétaire de filière"

    @OneToMany(mappedBy = "admin")
    @JsonIgnore
    private List<SOccupe> responsabilites;
}