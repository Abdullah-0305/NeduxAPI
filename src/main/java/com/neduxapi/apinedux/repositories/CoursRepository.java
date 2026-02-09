package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Integer> {
    // Pour l'EDT de l'étudiant : tous les cours de sa classe entre deux dates
    List<Cours> findByClasse_IdClasseAndJourSemaineBetweenOrderByHeureDebut(Integer idClasse, LocalDate start, LocalDate end);

    // Pour l'EDT du Prof : tous ses cours à lui
    List<Cours> findByProf_IdUtilisateurAndJourSemaineOrderByHeureDebut(Integer idProf, LocalDate jour);
}