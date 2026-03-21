package com.neduxapi.apinedux.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class LessonRequestDTO {
    private Integer idCours;
    private Integer idMatiere;
    private Integer idEnseignant;
    private Integer idSalle;
    private LocalDateTime date;
    private String startTime;
    private String endTime;

    @JsonProperty("idClasses")
    private List<Integer> idClasses;
}