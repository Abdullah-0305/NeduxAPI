package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Classe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClasseRepository extends JpaRepository<Classe, Integer> {
    boolean existsByNomClasseAndAnnee(String nom, Annee annee);

    // Pour retrouver la classe quand le C# envoie son nom
    java.util.Optional<Classe> findByNomClasse(String nomClasse);
}