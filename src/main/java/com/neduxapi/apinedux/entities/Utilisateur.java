package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "utilisateur")
@Inheritance(strategy = InheritanceType.JOINED) // Stratégie pour le triangle jaune
@DiscriminatorColumn(name = "type_utilisateur") // Colonne technique pour différencier les profils
@Getter @Setter
@NoArgsConstructor
public class Utilisateur {

    @Id
    @Column(name = "id_utilisateur")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUtilisateur;

    @Column(nullable = false, length = 50)
    private String nom;

    @Column(nullable = false, length = 50)
    private String prenom;

    @Column(nullable = false, length = 50)
    private String mail;

    private String adresse;

    @Column(length = 20)
    private String telephone;

    @Column(nullable = false)
    private String motDePasse;

    @Column(nullable = false, unique = true, length = 50)
    private String nomUtilisateur;

    private String profilePicture;

    @ManyToOne
    @JoinColumn(name = "id_etablissement")
    private Etablissement etablissement;

    // Dans Utilisateur.java

    @Transient // Cette annotation dit à Hibernate de ne pas créer de colonne "role"
    public String getRole() {
        if (this instanceof Admin) {
            return "ADMIN";
        } else if (this instanceof Prof) {
            return "PROFESSEUR";
        } else if (this instanceof Etudiant) {
            return "ELEVE";
        }
        return "USER";
    }
}