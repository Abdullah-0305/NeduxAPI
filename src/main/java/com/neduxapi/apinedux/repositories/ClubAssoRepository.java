package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.ClubAsso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClubAssoRepository extends JpaRepository<ClubAsso, Integer> {
    List<ClubAsso> findByEtablissement_IdEtablissementAndApprovalStatus(Integer idEtab, String status);

    // Alternative : Si tu veux TOUS les clubs d'un établissement (pour l'admin)
    List<ClubAsso> findByEtablissement_IdEtablissement(Integer idEtab);

    List<ClubAsso> findByResponsable_IdUtilisateur(Integer idResponsable);
}