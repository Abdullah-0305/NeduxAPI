package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Devoir;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DevoirRepository extends JpaRepository<Devoir, Integer> {

    // Pour que le prof voie ses devoirs créés
    List<Devoir> findByProf_IdUtilisateurOrderByDateRenduAsc(Integer idProf);

    // Pour que l'élève voie les devoirs de sa classe
    List<Devoir> findByClasses_IdClasseOrderByDateRenduAsc(Integer idClasse);
}