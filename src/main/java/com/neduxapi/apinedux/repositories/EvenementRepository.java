package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Evenement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EvenementRepository extends JpaRepository<Evenement, Integer> {
    List<Evenement> findByEtablissement_IdEtablissement(Integer idEtab);
}