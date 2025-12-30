package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "admin")
@PrimaryKeyJoinColumn(name = "id_utilisateur")
@DiscriminatorValue("ADMIN")
@Getter @Setter
public class Admin extends Utilisateur {

    private Integer niveauAcces;

    @Column(length = 50)
    private String departement;
}