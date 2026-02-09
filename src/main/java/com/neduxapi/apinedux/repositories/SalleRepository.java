package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalleRepository extends JpaRepository<Salle, Integer> {
    // Trouver les salles par type (Amphi, TP, etc.)
    List<Salle> findByTypeSalle(String typeSalle);

    // Trouver une salle par son numéro (ex: "201")
    Salle findByNumeroSalle(String numeroSalle);
}