package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Annee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AnneeRepository extends JpaRepository<Annee, Integer> {
    // Pour récupérer l'année scolaire en cours par exemple
    Optional<Annee> findByLibelleAnnee(String nomAnnee);

    Optional<Annee> findByEstActiveTrue();
}
