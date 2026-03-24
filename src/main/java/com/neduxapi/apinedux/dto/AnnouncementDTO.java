package com.neduxapi.apinedux.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AnnouncementDTO {
    private Integer id;
    private String content;
    private String fileUrl;
    private String fileName;
    private String date;
    private String auteurNom;
}
