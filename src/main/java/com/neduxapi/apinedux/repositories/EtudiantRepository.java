package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {

    // Recherche par ID de l'établissement rattaché à la classe
    List<Etudiant> findByClasse_Etablissement_IdEtablissement(Integer idEtablissement);

    // Recherche par ID de classe ET ID de l'établissement
    List<Etudiant> findByClasse_IdClasseAndClasse_Etablissement_IdEtablissement(Integer idClasse, Integer idEtablissement);
}