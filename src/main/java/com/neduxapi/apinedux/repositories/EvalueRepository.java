package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Evalue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EvalueRepository extends JpaRepository<Evalue, Integer> {
    // Récupérer toutes les notes d'un étudiant pour une matière (ressource) précise
    List<Evalue> findByEtudiant_IdUtilisateurAndRessource_IdRessources(Integer idEtudiant, Integer idRessource);

    // Récupérer toutes les notes d'un étudiant pour son bulletin
    List<Evalue> findByEtudiant_IdUtilisateur(Integer idEtudiant);
}