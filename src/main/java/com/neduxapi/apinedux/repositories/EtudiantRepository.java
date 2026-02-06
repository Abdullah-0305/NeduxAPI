package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {
    Optional<Etudiant> findByNumeroEtudiant(String numeroEtudiant);
}
