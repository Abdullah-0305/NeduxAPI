package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.LessonRequestDTO;
import com.neduxapi.apinedux.entities.*;
import com.neduxapi.apinedux.repositories.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CoursService {

    @Autowired
    private final CoursRepository coursRepository;

    @Autowired
    private final SalleRepository salleRepository;

    @Autowired
    private final ProfRepository profRepository;

    @Autowired
    private final RessourcesRepository ressourcesRepository;

    @Autowired
    private final ClasseRepository classeRepository;

    public List<Cours> findAll() {
        return coursRepository.findAll();
    }

    public Cours findById(Integer id) {
        return coursRepository.findById(id).orElse(null);
    }

    public Cours save(Cours cours) {
        return coursRepository.save(cours);
    }

    @Transactional
    public void saveOrUpdate(LessonRequestDTO dto) {
        LocalTime start = LocalTime.parse(dto.getStartTime());
        LocalTime end = LocalTime.parse(dto.getEndTime());

        Salle salle = salleRepository.findById(dto.getIdSalle())
                .orElseThrow(() -> new RuntimeException("Salle introuvable"));
        Prof prof = profRepository.findById(dto.getIdEnseignant())
                .orElseThrow(() -> new RuntimeException("Professeur introuvable"));
        Ressources res = ressourcesRepository.findById(dto.getIdMatiere())
                .orElseThrow(() -> new RuntimeException("Matière introuvable"));

        // --- CAS 1 : UPDATE (L'ID existe déjà) ---
        if (dto.getIdCours() != null && dto.getIdCours() > 0) {
            Cours existingCours = coursRepository.findById(dto.getIdCours())
                    .orElseThrow(() -> new RuntimeException("Cours introuvable pour l'ID : " + dto.getIdCours()));

            // On met à jour l'objet existant (pas de new !)
            existingCours.setJourSemaine(dto.getDate().toLocalDate());
            existingCours.setHeureDebut(start);
            existingCours.setHeureFin(end);
            existingCours.setSalle(salle);
            existingCours.setProf(prof);
            existingCours.setRessource(res);

            // Note: On ne change généralement pas la classe lors d'un update d'un cours spécifique
            // car cela casserait l'EDT de la classe concernée.

            coursRepository.save(existingCours);
        }
        // --- CAS 2 : INSERT (Création groupée pour plusieurs classes) ---
        else {
            if (dto.getIdClasses() == null || dto.getIdClasses().isEmpty()) {
                throw new RuntimeException("La liste des IDs de classes est vide.");
            }

            for (Integer idClasse : dto.getIdClasses()) {
                Cours newCours = new Cours(); // Nouveau car ID = 0
                newCours.setJourSemaine(dto.getDate().toLocalDate());
                newCours.setHeureDebut(start);
                newCours.setHeureFin(end);
                newCours.setSalle(salle);
                newCours.setProf(prof);
                newCours.setRessource(res);

                Classe classe = classeRepository.findById(idClasse)
                        .orElseThrow(() -> new RuntimeException("Classe ID " + idClasse + " introuvable"));
                newCours.setClasse(classe);

                coursRepository.save(newCours);
            }
        }
    }

    public void delete(Integer id) {
        coursRepository.deleteById(id);
    }
}
