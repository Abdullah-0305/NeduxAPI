package com.neduxapi.apinedux.dto;

import lombok.Data;

@Data
public class DocumentDTO {
    private Integer idDocument;
    private String nomOriginal;
    private String nomStockage;
    private String typeDocument;
    private String dateDepot; // Formatée en String pour le front
}