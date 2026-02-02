package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Annonces;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnoncesRepository extends JpaRepository<Annonces, Integer> {
}
