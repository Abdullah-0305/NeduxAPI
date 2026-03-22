package com.neduxapi.apinedux.dto;

import lombok.Data;

import java.util.List;

@Data
public class ControleItemDTO {
    private int idControle;
    private String titre;
    private int idRessource;
    private String nomRessource;
    private int idClasse;
    private String nomClasse;
    private double coefficient;
    private String date;
    private double noteSur;
    private String appreciation;
    private List<NoteItemDTO> notes;
}
