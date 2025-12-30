package com.neduxapi.apinedux.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "notes")
@Getter @Setter
public class Notes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idNote;

    @Column(length = 50)
    private String typeEvaluation;

    @Column(length = 50)
    private String nomDevoir;

    private Integer note;
    private Integer noteMax;
    private String appreciation;
    private LocalDate dateSaisie;
    private Integer coefficient;
}