package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FiliereRepository extends JpaRepository<Filiere, Integer> {
    Filiere findByNomFiliere(String nomFiliere);
}