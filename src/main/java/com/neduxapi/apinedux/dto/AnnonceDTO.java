package com.neduxapi.apinedux.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AnnonceDTO {
    private Integer id;
    private String title;
    private String content;
    private String sender;
    private LocalDateTime date;
    private String targetAudience;
    private boolean isRead; // On le calculera dynamiquement
}
