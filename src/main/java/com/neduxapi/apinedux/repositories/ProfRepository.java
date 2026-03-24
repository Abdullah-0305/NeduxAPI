package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Prof;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProfRepository extends JpaRepository<Prof, Integer> {

    // Cette méthode va chercher les profs qui ont la ressource avec cet ID dans leur liste 'ressources'
    List<Prof> findByRessources_IdRessources(Integer idRessource);

    // Si tu préfères chercher par le titre de la matière (ex: "Maths")
    List<Prof> findByRessources_Titre(String titre);

    Prof findByNom(String nom);

    @Modifying
    @Query(value = "DELETE FROM prof_ressources WHERE id_prof = :id", nativeQuery = true)
    void deleteLiensRessources(@Param("id") Integer id);
}