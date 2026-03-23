package com.neduxapi.apinedux.dto;

import lombok.Data;

@Data
public class StudentGradeDetailDTO {
    private Integer idNote;
    private Double valeur;
    private Double noteSur;
    private Double coefficient;
    private boolean isManual = false;
    private String nomEvaluation;
    private String dateEvaluation;
    private Double moyenneClasse;
    private Double noteMin;
    private Double noteMax;
    private String appreciation;
}