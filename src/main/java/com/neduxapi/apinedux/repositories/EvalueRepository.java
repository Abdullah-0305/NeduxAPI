package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Evalue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EvalueRepository extends JpaRepository<Evalue, Integer> {
    // Pour le bulletin mobile : toutes les notes d'un élève pour un semestre
    List<Evalue> findByEtudiant_IdUtilisateurAndSemestre(Integer idEtudiant, Integer semestre);
}