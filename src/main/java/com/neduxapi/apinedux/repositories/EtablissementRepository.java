package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Etablissement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EtablissementRepository extends JpaRepository<Etablissement, Integer> {

    // Pour vérifier si le code existe lors du register
    boolean existsByCodeEtablissement(String codeEtablissement);

    // Pour retrouver l'établissement complet par son code
    Optional<Etablissement> findByCodeEtablissement(String codeEtablissement);
}