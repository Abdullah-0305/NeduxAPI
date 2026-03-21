package com.neduxapi.apinedux.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "ressources")
@Getter @Setter
public class Ressources {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idRessources;

    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne
    @JoinColumn(name = "id_etablissement")
    private Etablissement etablissement;

    // Dossiers racines de la ressource (ceux qui n'ont pas de parent)
    @OneToMany(mappedBy = "ressource", cascade = CascadeType.ALL)
    private List<DossierRessource> dossiers;
}