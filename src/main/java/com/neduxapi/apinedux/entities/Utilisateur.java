package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Table(name = "utilisateur")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "type_utilisateur")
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

    // CORRECTION : Cascade pour que la suppression d'un utilisateur nettoie ses vues et annonces
    @OneToMany(mappedBy = "utilisateur", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<AnnonceVue> annoncesLues;

    @OneToMany(mappedBy = "expediteur", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Annonces> annoncesPubliees;

    @Transient
    public String getRole() {
        if (this instanceof Admin) return "ADMIN";
        else if (this instanceof Prof) return "PROFESSEUR";
        else if (this instanceof Etudiant) return "ELEVE";
        return "USER";
    }
}