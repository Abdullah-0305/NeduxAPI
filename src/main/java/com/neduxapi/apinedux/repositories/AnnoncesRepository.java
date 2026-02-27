package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Annonces;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnoncesRepository extends JpaRepository<Annonces, Integer> {

    @Query("SELECT a FROM Annonces a WHERE a.etablissement.idEtablissement = :idEtab " +
            "AND (a.cible = 'TOUS' OR a.cible = 'PROF' OR a.prof.idUtilisateur = :profId) " +
            "ORDER BY a.datePublication DESC")
    List<Annonces> findAnnoncesPourProf(@Param("profId") Integer profId, @Param("idEtab") Integer idEtablissement);

    @Query("SELECT a FROM Annonces a WHERE a.etablissement.idEtablissement = :idEtab " +
            "AND (a.cible = 'TOUS' OR a.cible = 'ETUDIANT' OR a.cible = :classeId) " +
            "AND (a.dateExpiration IS NULL OR a.dateExpiration > CURRENT_TIMESTAMP) " +
            "ORDER BY a.datePublication DESC")
    List<Annonces> findAnnoncesPourEtudiant(@Param("classeId") String classeId, @Param("idEtab") Integer idEtablissement);

    List<Annonces> findByEtablissement_IdEtablissementOrderByDatePublicationDesc(Integer idEtablissement);
}