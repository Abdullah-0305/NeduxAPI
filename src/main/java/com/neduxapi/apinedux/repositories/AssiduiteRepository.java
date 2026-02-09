package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Assiduite;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AssiduiteRepository extends JpaRepository<Assiduite, Integer> {

    // Filtre par ID Etablissement
    List<Assiduite> findByEtudiant_Classe_Etablissement_IdEtablissement(Integer idEtablissement);

    // Filtre par ID Classe ET ID Etablissement
    List<Assiduite> findByEtudiant_Classe_IdClasseAndEtudiant_Classe_Etablissement_IdEtablissement(Integer idClasse, Integer idEtablissement);
}