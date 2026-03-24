package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Ressources;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RessourcesRepository extends JpaRepository<Ressources, Integer> {

    List<Ressources> findByEtablissement_IdEtablissement(Integer idEtab);

    @Query("SELECT r FROM Classe c JOIN c.ressources r WHERE c.idClasse = :idClasse")
    List<Ressources> findByClasseId(@Param("idClasse") Integer idClasse);

    Optional<Ressources> findByTitre(String titre);

    boolean existsByTitre(String titre);

    // --- LA SOLUTION EST ICI ---
    @Modifying
    @Query(value = "DELETE FROM prof_ressources WHERE id_ressource = :idRessource", nativeQuery = true)
    void deleteLiensProfesseurs(@Param("idRessource") Integer idRessource);

    // --- NOUVEAU : Casser le lien avec les classes ---
    @Modifying
    @Query(value = "DELETE FROM classe_ressources WHERE id_ressource = :idRessource", nativeQuery = true)
    void deleteLiensClasses(@Param("idRessource") Integer idRessource);
}