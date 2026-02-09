package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Etablissement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EtablissementRepository extends JpaRepository<Etablissement, Integer> {
    Etablissement findByNomEtablissement(String nom);

    Optional<Etablissement> findByCodeEtablissement(String code);
}