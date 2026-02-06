package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Assiduite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssiduiteRepository extends JpaRepository<Assiduite, Integer> {
    // Trouve par l'ID de l'étudiant (hérité d'Utilisateur)
    List<Assiduite> findByEtudiant_IdUtilisateur(Integer idEtudiant);

    // Trouve toutes les absences où le justificatif est absent
    List<Assiduite> findByJustifieeFalse();
}
