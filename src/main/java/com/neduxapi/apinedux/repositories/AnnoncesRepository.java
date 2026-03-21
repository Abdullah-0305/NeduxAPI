package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Annonces;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnoncesRepository extends JpaRepository<Annonces, Integer> {

    /**
     * Récupère les annonces visibles par un utilisateur selon son rôle et son établissement.
     * On récupère : Les annonces pour "Tout le monde" OU les annonces spécifiques à son rôle.
     */
    @Query("SELECT a FROM Annonces a WHERE a.etablissement.idEtablissement = :idEtab " +
            "AND (a.cible = 'Tout le monde' OR a.cible = :role) " +
            "ORDER BY a.datePublication DESC")
    List<Annonces> findByCibleAndEtablissement(@Param("role") String role, @Param("idEtab") Integer idEtab);

    // Pour l'admin : voir absolument tout ce qui a été envoyé dans son établissement
    List<Annonces> findByEtablissement_IdEtablissementOrderByDatePublicationDesc(Integer idEtab);

    List<Annonces> findByEtablissement_IdEtablissementAndCibleInOrderByDatePublicationDesc(
            Integer idEtab,
            List<String> cibles
    );
}