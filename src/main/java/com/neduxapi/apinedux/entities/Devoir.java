package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "devoirs")
@Getter @Setter
@NoArgsConstructor
public class Devoir {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDevoir;

    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDateTime datePublication;
    @PrePersist
    protected void onCreate() {
        this.datePublication = LocalDateTime.now();
    }

    private LocalDateTime dateRendu;

    @ManyToOne
    @JoinColumn(name = "id_ressource", nullable = false)
    private Ressources ressource;

    @ManyToOne
    @JoinColumn(name = "id_prof", nullable = false)
    private Prof prof;

    @ManyToMany
    @JoinTable(
            name = "devoir_classes",
            joinColumns = @JoinColumn(name = "id_devoir"),
            inverseJoinColumns = @JoinColumn(name = "id_classe")
    )
    private List<Classe> classes = new ArrayList<>();
}