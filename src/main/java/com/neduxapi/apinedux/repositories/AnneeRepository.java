package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Annee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnneeRepository extends JpaRepository<Annee, Integer> {
}
