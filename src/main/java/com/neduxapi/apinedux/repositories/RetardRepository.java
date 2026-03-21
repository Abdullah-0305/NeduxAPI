package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Retard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RetardRepository extends JpaRepository<Retard, Integer> {
    List<Retard> findByEtudiant_IdUtilisateurOrderByDateHeurePrevueDesc(Integer idEtudiant);
    List<Retard> findByEtudiant_Classe_Etablissement_IdEtablissement(Integer idEtab);
    List<Retard> findByEtudiant_Classe_IdClasseAndEtudiant_Classe_Etablissement_IdEtablissement(Integer idCl, Integer idEtab);
}
