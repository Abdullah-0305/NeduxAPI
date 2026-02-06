package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FiliereRepository extends JpaRepository<Filiere, Integer> {
    List<Filiere> findByEtablissement_IdEtablissement(Integer idEtablissement);
}
