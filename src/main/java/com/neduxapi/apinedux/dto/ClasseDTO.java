package com.neduxapi.apinedux.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ClasseDTO {
    private Integer idClasse;
    private String nomClasse;
    private String niveau;
}