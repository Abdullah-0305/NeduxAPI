package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Annonces;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AnnoncesRepository extends JpaRepository<Annonces, Integer> {
    List<Annonces> findByDateExpirationAfterOrDateExpirationIsNull(LocalDate date);
}
