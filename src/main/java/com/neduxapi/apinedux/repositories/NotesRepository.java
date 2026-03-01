package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Notes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NotesRepository extends JpaRepository<Notes, Integer> {
    // Pour retrouver le "contenant" du devoir lors de la saisie
    Optional<Notes> findByNomDevoir(String nomDevoir);
}