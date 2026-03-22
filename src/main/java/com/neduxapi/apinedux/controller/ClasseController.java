package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.ClasseDTO;
import com.neduxapi.apinedux.entities.Classe;
import com.neduxapi.apinedux.entities.Etablissement;
import com.neduxapi.apinedux.repositories.RessourcesRepository;
import com.neduxapi.apinedux.services.ClasseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api") // On part de /api pour matcher tes URLs C#
@CrossOrigin("*")
@Tag(name = "Classe")
public class ClasseController {

    @Autowired
    private ClasseService classeService;

    @Autowired
    private RessourcesRepository ressourcesRepository;

    // --- ENDPOINTS CLASSIQUES ---

    @Operation(summary = "Récupérer les classes d'un établissement")
    @GetMapping("/classes/etablissement/{idEtab}")
    public List<Classe> getByEtab(@PathVariable Integer idEtab) {
        return classeService.findAllByEtab(idEtab);
    }

    @Operation(summary = "Créer une classe liée à un établissement")
    @PostMapping("/classes/{idEtab}")
    public ResponseEntity<Classe> create(@PathVariable Integer idEtab, @RequestBody Classe classe) {
        Etablissement etab = new Etablissement();
        etab.setIdEtablissement(idEtab);
        classe.setEtablissement(etab);
        return ResponseEntity.status(201).body(classeService.save(classe, idEtab));
    }

    @DeleteMapping("/classes/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        classeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // --- ENDPOINTS POUR LES RESSOURCES (Appelés par WPF) ---

    @Operation(summary = "A. Récupérer tous les noms de ressources")
    @GetMapping("/ressources")
    public List<String> getAllRessources() {
        return ressourcesRepository.findAll().stream()
                .map(r -> r.getTitre())
                .toList();
    }

    @Operation(summary = "Récupérer les ressources d'une classe au sein d'un établissement")
    @GetMapping("/classes/{idEtab}/{className}/ressources")
    public List<String> getClassResources(@PathVariable Integer idEtab, @PathVariable String className) {
        return classeService.getRessourcesByClassName(className, idEtab);
    }

    @Operation(summary = "C. Mettre à jour les ressources d'une classe")
    @PutMapping("/classes/{className}/ressources")
    public ResponseEntity<String> updateResources(@PathVariable String className, @RequestBody List<String> resources) {
        try {
            classeService.updateResources(className, resources);
            return ResponseEntity.ok("Matières mises à jour pour la classe " + className);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @Operation(summary = "Récupérer les classes suivies par un professeur (via ses ressources)")
    @GetMapping("/classes/prof/{idProf}")
    public List<ClasseDTO> getClassesByProf(@PathVariable Integer idProf) {
        return classeService.getClassesByProf(idProf);
    }
}