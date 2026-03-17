package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Assiduite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AssiduiteRepository extends JpaRepository<Assiduite, Integer> {
    List<Assiduite> findByEtudiant_Classe_Etablissement_IdEtablissement(Integer idEtab);
    List<Assiduite> findByEtudiant_Classe_IdClasseAndEtudiant_Classe_Etablissement_IdEtablissement(Integer idCl, Integer idEtab);
    List<Assiduite> findByEtudiant_IdUtilisateurOrderByDateDebutDesc(Integer idEtudiant);
}