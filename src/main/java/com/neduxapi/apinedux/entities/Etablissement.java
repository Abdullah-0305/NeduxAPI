package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "etablissement")
@Getter @Setter
public class Etablissement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEtablissement;

    @Column(unique = true, nullable = false)
    private String codeEtablissement; // C'est ce code qu'on vérifiera au register

    private String nomEtablissement;
    private String adresse;
    private String ville;
    private String telephone;

    // Optionnel : Un établissement contient plusieurs utilisateurs
    @OneToMany(mappedBy = "etablissement")
    private List<Utilisateur> utilisateurs;
}