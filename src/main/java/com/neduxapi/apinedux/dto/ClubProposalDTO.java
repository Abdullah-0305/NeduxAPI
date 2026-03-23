package com.neduxapi.apinedux.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ClubProposalDTO {
    private Integer idClub;
    private String nom;
    private String iconName;
    private String status; // PENDING, APPROVED, REJECTED
    private String reasonRejection; // Pourquoi l'admin a refusé
    private String dateCreation;
}
