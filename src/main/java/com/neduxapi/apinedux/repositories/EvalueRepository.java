package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Evalue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EvalueRepository extends JpaRepository<Evalue, Integer> {
    // Récupérer toutes les notes d'un étudiant
    List<Evalue> findByEtudiant_IdUtilisateur(Integer idEtudiant);

    // Récupérer toutes les notes d'un module/matière
    List<Evalue> findByRessource_IdRessource(Integer idRessource);
}
