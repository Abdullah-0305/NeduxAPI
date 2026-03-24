package com.neduxapi.apinedux.controller;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.neduxapi.apinedux.entities.ClubAsso;
import com.neduxapi.apinedux.entities.Etudiant;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "announcements")
@Getter
@Setter
public class Announcement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAnnouncement;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    private String filePath; // Stocke le nom ou l'URL du fichier (Image/PDF)
    private String fileName; // Nom d'origine du fichier

    private LocalDateTime datePublication = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "id_club")
    @JsonIgnore
    private ClubAsso club;

    @ManyToOne
    @JoinColumn(name = "id_auteur")
    private Etudiant auteur;
}
