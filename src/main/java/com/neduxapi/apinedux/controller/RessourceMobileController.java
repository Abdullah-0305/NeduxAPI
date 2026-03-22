package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.CourseMaterialDTO;
import com.neduxapi.apinedux.services.RessourceMobileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mobile/ressources")
@RequiredArgsConstructor
@CrossOrigin("*")
public class RessourceMobileController {

    private final RessourceMobileService service;

    @GetMapping("/classe/{idClasse}")
    public ResponseEntity<List<CourseMaterialDTO>> getContenus(@PathVariable Integer idClasse) {
        return ResponseEntity.ok(service.getContenusPourClasse(idClasse));
    }
}
