package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "documents_etudiants")
@Getter @Setter
@NoArgsConstructor
public class DocumentEtudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDocument;

    private String nomOriginal; // ex: "CNI_recto.pdf"
    private String nomStockage; // ex: "DOC_6_1710782400_CNI_recto.pdf"
    private String typeDocument; // ex: "Identité", "Scolarité", "Autre"
    private LocalDateTime dateDepot;

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;
}
