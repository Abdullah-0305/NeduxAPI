package com.neduxapi.apinedux.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SchoolEventDTO {
    private Integer id;

    // On aligne sur le JSON : "titre"
    @JsonProperty("titre")
    private String title;

    // On aligne sur le JSON : "typeEvenement"
    @JsonProperty("typeEvenement")
    private String eventType;

    // On aligne sur le JSON : "dateDebut"
    @JsonProperty("dateDebut")
    private LocalDateTime startDate;

    // On aligne sur le JSON : "dateFin"
    @JsonProperty("dateFin")
    private LocalDateTime endDate;

    @JsonProperty("etablissementId")
    private Integer etablissementId;
}