package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Justificatif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JustificatifRepository extends JpaRepository<Justificatif, Integer> {
    List<Justificatif> findByEtudiant_IdUtilisateur(Integer idEtudiant);
    List<Justificatif> findByStatut(String statut); // ex: "EN_ATTENTE"
}
