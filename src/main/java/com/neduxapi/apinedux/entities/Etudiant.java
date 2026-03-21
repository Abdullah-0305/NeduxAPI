package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.neduxapi.apinedux.entities.Utilisateur;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "etudiants")
@PrimaryKeyJoinColumn(name = "id_utilisateur")
@DiscriminatorValue("ETUDIANT")
@Getter @Setter @NoArgsConstructor
public class Etudiant extends Utilisateur {

    private String numeroEtudiant;

    @ManyToOne
    @JoinColumn(name = "id_classe")
    private Classe classe; // Lien vers la structure qu'on a créé

    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Assiduite> absences; // Pour le module assiduité

    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Evalue> notes; // Pour le module résultats

    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Compose> composes;
}