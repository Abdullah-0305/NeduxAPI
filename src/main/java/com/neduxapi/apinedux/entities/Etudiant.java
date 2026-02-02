package com.neduxapi.apinedux.entities;

import com.neduxapi.apinedux.entities.Utilisateur;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "etudiant")
@PrimaryKeyJoinColumn(name = "id_utilisateur") // La PK de l'étudiant est la FK de l'utilisateur
@DiscriminatorValue("ETUDIANT") // Valeur dans la colonne type_utilisateur
@Getter @Setter
public class Etudiant extends Utilisateur {

    @Column(unique = true, nullable = false, length = 50)
    private String numeroEtudiant;

    private LocalDate dateNaissance;

    private String adresse;

    private String telephone;

    @ManyToOne
    @JoinColumn(name = "id_classe")
    private Classe classe;
}