package com.neduxapi.apinedux.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClubResponseDTO {
    private Integer idClub;
    private String nom;
    private String description;
    private String responsable;
    private String imagePath;
    private boolean estPublic;
}