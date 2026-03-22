package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Ressources;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RessourcesRepository extends JpaRepository<Ressources, Integer> {

    // Pour l'admin : voir toutes les matières de son école
    List<Ressources> findByEtablissement_IdEtablissement(Integer idEtab);

    @Query("SELECT r FROM Classe c JOIN c.ressources r WHERE c.idClasse = :idClasse")
    List<Ressources> findByClasseId(@Param("idClasse") Integer idClasse);

    Optional<Ressources> findByTitre(String titre);
    void deleteByTitre(String titre);

    boolean existsByTitre(String titre);
}