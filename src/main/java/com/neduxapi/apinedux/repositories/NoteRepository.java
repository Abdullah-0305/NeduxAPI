package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Notes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Notes, Integer> {
    // Trouver les devoirs d'un certain type pour une date
    List<Notes> findByTypeEvaluationAndDateSaisie(String type, LocalDate date);
}
