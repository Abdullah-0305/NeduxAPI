package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Cours;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Integer> {
    // Filtres pour les Classes (par Nom)
    List<Cours> findByClasse_NomClasseAndJourSemaine(String nom, LocalDate date);
    List<Cours> findByClasse_NomClasseAndJourSemaineBetweenOrderByJourSemaineAscHeureDebutAsc(String nom, LocalDate start, LocalDate end);

    // Filtres pour les Professeurs (par ID)
    List<Cours> findByProf_IdUtilisateurAndJourSemaine(Integer idProf, LocalDate date);
    List<Cours> findByProf_IdUtilisateurAndJourSemaineBetweenOrderByJourSemaineAscHeureDebutAsc(Integer idProf, LocalDate start, LocalDate end);

    // Filtres pour les Salles (par ID)
    List<Cours> findBySalle_IdSalleAndJourSemaineBetweenOrderByJourSemaineAscHeureDebutAsc(Integer idSalle, LocalDate start, LocalDate end);

    @Modifying
    @Transactional
    @Query("DELETE FROM Assiduite a WHERE a.cours.idCours IN (" +
            "SELECT c.idCours FROM Cours c WHERE c.classe.nomClasse = :nomClasse " +
            "AND c.jourSemaine BETWEEN :start AND :end)")
    void deleteAssiduitasByPeriod(String nomClasse, LocalDate start, LocalDate end);

    // ÉTAPE B : Supprimer les cours (Ta méthode actuelle)
    @Modifying
    @Transactional
    @Query("DELETE FROM Cours c WHERE c.classe.nomClasse = :nomClasse " +
            "AND c.jourSemaine BETWEEN :start AND :end")
    void deleteByClasseAndPeriod(String nomClasse, LocalDate start, LocalDate end);

    @Query("SELECT c FROM Cours c " +
            "WHERE c.jourSemaine = :jour " +
            "AND c.heureDebut = :debut " +
            "AND c.salle.idSalle = :idSalle " +
            "AND c.prof.idUtilisateur = :idProf")
    List<Cours> findSimultaneousCourses(
            @Param("jour") LocalDate jour,
            @Param("debut") LocalTime debut,
            @Param("idSalle") Integer idSalle,
            @Param("idProf") Integer idProf);
}