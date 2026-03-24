package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Devoir;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DevoirRepository extends JpaRepository<Devoir, Integer> {

    List<Devoir> findByProf_IdUtilisateurOrderByDateRenduAsc(Integer idProf);

    // Cette méthode gère les deux cas :
    // Si idRessource est fourni -> Filtre par Classe AND Matière
    // Si idRessource est null -> Filtre uniquement par Classe
    List<Devoir> findByClasses_IdClasseAndRessource_IdRessourcesOrderByDateRenduAsc(Integer idClasse, Integer idRessource);

    // On garde celle-ci pour le cas simple sans paramètre optionnel
    List<Devoir> findByClasses_IdClasseOrderByDateRenduAsc(Integer idClasse);

    @Modifying
    @Query(value = "DELETE FROM devoir_classes WHERE id_devoir = :id", nativeQuery = true)
    void deleteLiensClasses(@Param("id") Integer id);
}