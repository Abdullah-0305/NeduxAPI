package com.neduxapi.apinedux.dto;

import lombok.Data;
import java.util.List;

@Data
public class StudentSubjectGradesDTO {
    private Integer idRessource;
    private String nomRessource;
    private List<String> nomsProfesseurs;
    private List<StudentGradeDetailDTO> notes;
}
