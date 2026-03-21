package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface SalleRepository extends JpaRepository<Salle, Integer> {

    // On cherche les salles qui ont un cours qui commence avant la fin demandée
    // ET qui finit après le début demandé.
    @Query("SELECT s FROM Salle s WHERE s.idSalle NOT IN (" +
            "SELECT c.salle.idSalle FROM Cours c " +
            "WHERE c.jourSemaine = :date " +
            "AND c.heureDebut < :end " +
            "AND c.heureFin > :start" +
            ")")
    List<Salle> findAvailableRooms(
            @Param("date") LocalDate date,
            @Param("start") LocalTime start,
            @Param("end") LocalTime end);

    // Trouve une salle par son numéro exact
    Salle findByNumeroSalle(String numeroSalle);
}