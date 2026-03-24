package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.ClasseDTO;
import com.neduxapi.apinedux.entities.Classe;
import com.neduxapi.apinedux.entities.Etablissement;
import com.neduxapi.apinedux.entities.Ressources;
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
@RequestMapping("/api")
@CrossOrigin("*")
@Tag(name = "Classe")
public class ClasseController {

    @Autowired
    private ClasseService classeService;

    @Autowired
    private RessourcesRepository ressourcesRepository;

    @Operation(summary = "Récupérer les classes d'un établissement (DTO)")
    @GetMapping("/classes/etablissement/{idEtab}")
    public List<ClasseDTO> getByEtab(@PathVariable Integer idEtab) {
        return classeService.findAllByEtab(idEtab);
    }

    @Operation(summary = "Créer une classe (Retourne DTO)")
    @PostMapping("/classes/{idEtab}")
    public ResponseEntity<ClasseDTO> create(@PathVariable Integer idEtab, @RequestBody Classe classe) {
        Etablissement etab = new Etablissement();
        etab.setIdEtablissement(idEtab);
        classe.setEtablissement(etab);
        return ResponseEntity.status(201).body(classeService.save(classe, idEtab));
    }

    @Operation(summary = "Récupérer les classes suivies par un professeur")
    @GetMapping("/classes/prof/{idProf}")
    public List<ClasseDTO> getClassesByProf(@PathVariable Integer idProf) {
        return classeService.getClassesByProf(idProf);
    }

    // --- Endpoints Ressources ---

    @GetMapping("/ressources")
    public List<String> getAllRessources() {
        return ressourcesRepository.findAll().stream()
                .map(Ressources::getTitre)
                .toList();
    }

    @GetMapping("/classes/{idEtab}/{className}/ressources")
    public List<String> getClassResources(@PathVariable Integer idEtab, @PathVariable String className) {
        return classeService.getRessourcesByClassName(className, idEtab);
    }

    @PutMapping("/classes/{className}/ressources")
    public ResponseEntity<String> updateResources(@PathVariable String className, @RequestBody List<String> resources) {
        try {
            classeService.updateResources(className, resources);
            return ResponseEntity.ok("Matières mises à jour");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/classes/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        classeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Récupérer les classes d'un prof filtrées par une matière spécifique")
    @GetMapping("/classes/prof/{idProf}/ressource/{idRessource}")
    public List<ClasseDTO> getClassesByProfAndRessource(@PathVariable Integer idProf, @PathVariable Integer idRessource) {
        return classeService.getClassesByProfAndRessource(idProf, idRessource);
    }
}