package com.neduxapi.apinedux.dto;

import java.time.LocalDate;

public record NoteMobileDTO(
        String nomDevoir,
        Double note,
        Double max,
        Double coeff,
        String appreciation,
        LocalDate date
) {}