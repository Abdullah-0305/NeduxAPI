package com.neduxapi.apinedux.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClubResponseDTO {
    private Integer idClub;
    private String nom;
    private String description;
    private String schedule;
    private String location;
    private String responsable; // Contiendra "Prénom Nom"
    private String iconName;
    private String gradientStart;
    private String gradientEnd;
    private String approvalStatus;
    private String motivation;
    private String reasonRejection;
    private Boolean estPublic;
}