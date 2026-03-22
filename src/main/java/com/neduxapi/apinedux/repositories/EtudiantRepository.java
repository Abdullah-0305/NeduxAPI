package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {

    // Pour éviter les doublons lors du register
    boolean existsByNomUtilisateur(String nomUtilisateur);

    List<Etudiant> findByClasse_Etablissement_IdEtablissement(Integer idEtablissement);

    List<Etudiant> findByClasse_IdClasseAndClasse_Etablissement_IdEtablissement(Integer idClasse, Integer idEtablissement);

    List<Etudiant> findByClasse_IdClasse(Integer idClasse);
}