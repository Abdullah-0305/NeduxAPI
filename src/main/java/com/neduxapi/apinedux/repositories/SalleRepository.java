package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalleRepository extends JpaRepository<Salle, Integer> {
    List<Salle> findByCapaciteGreaterThanEqual(Integer minCapacite);
}
