package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Notes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotesRepository extends JpaRepository<Notes, Integer> {

    // 1. OK - Utilise l'ID de la ressource (vérifie bien le nom idRessources avec un 's')
    List<Notes> findByRessource_IdRessources(Integer idRessource);

    // 2. CORRIGÉ - On passe par l'entité Prof pour trouver les ressources
    @Query("SELECT n FROM Notes n JOIN Prof p ON n.ressource MEMBER OF p.ressources WHERE p.idUtilisateur = :idProf")
    List<Notes> findByProfesseurId(@Param("idProf") Integer idProf);

    // 3. OK
    List<Notes> findByClasse_IdClasse(Integer idClasse);
}