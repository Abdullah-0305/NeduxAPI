package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Classe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClasseRepository extends JpaRepository<Classe, Integer> {
    boolean existsByNomClasseAndAnnee(String nom, Annee annee);

    // Pour retrouver la classe quand le C# envoie son nom
    Optional<Classe> findByNomClasse(String nomClasse);

    List<Classe> findByEtablissement_IdEtablissement(Integer idEtablissement);

    Optional<Classe> findByNomClasseAndEtablissement_IdEtablissement(String nom, Integer idEtab);

    boolean existsByNomClasseAndAnneeAndEtablissement_IdEtablissement(String nom, Annee annee, Integer idEtab);

    @Query("SELECT DISTINCT c FROM Classe c " +
            "JOIN c.ressources r " +
            "JOIN Prof p ON r MEMBER OF p.ressources " +
            "WHERE p.idUtilisateur = :idProf")
    List<Classe> findClassesByProfId(@Param("idProf") Integer idProf);

    @Modifying
    @Query(value = "DELETE FROM classe_ressources WHERE id_classe = :id", nativeQuery = true)
    void deleteLiensRessources(@Param("id") Integer id);

    @Modifying
    @Query(value = "DELETE FROM devoir_classes WHERE id_classe = :id", nativeQuery = true)
    void deleteLiensDevoirs(@Param("id") Integer id);

    @Query("SELECT DISTINCT c FROM Classe c " +
            "JOIN c.ressources r " +
            "JOIN Prof p ON r MEMBER OF p.ressources " +
            "WHERE p.idUtilisateur = :idProf AND r.idRessources = :idRessource")
    List<Classe> findClassesByProfIdAndRessourceId(@Param("idProf") Integer idProf, @Param("idRessource") Integer idRessource);
}