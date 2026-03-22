package com.neduxapi.apinedux.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class CourseMaterialDTO {
    private int idRessource;
    private String titre;
    private String description;
    private List<CourseResourceDTO> resources = new ArrayList<>();
}
