package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Justificatif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JustificatifRepository extends JpaRepository<Justificatif, Integer> {
    // Retrouver les documents d'un élève
    List<Justificatif> findByEtudiant_IdUtilisateur(Integer idEtudiant);

    // Filtrer par statut (si tu as un champ String ou Enum 'statut')
    List<Justificatif> findByStatut(String statut);
}
