package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "contenu_cours")
@Getter
@Setter
public class ContenuCours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idContenu;
    private String titre;
    @Column(columnDefinition = "TEXT")
    private String texte;
    private String urlFichier; // Chemin vers ./cours_docs/
}