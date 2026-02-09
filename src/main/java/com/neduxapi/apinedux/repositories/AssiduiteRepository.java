package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Assiduite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssiduiteRepository extends JpaRepository<Assiduite, Integer> {
    // Pour l'étudiant : voir ses absences
    List<Assiduite> findByEtudiant_IdUtilisateur(Integer idEtudiant);

    // Pour l'admin : voir ce qui n'est pas encore justifié
    List<Assiduite> findByJustifieFalse();
}