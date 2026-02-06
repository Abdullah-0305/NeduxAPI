package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Integer> {
    // Filtre par classe
    List<Cours> findByClasse_IdClasse(Integer idClasse);

    // Filtre par professeur
    List<Cours> findByProf_IdUtilisateur(Integer idProf);
}
