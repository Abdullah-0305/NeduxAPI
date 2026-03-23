package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Compose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ComposeRepository extends JpaRepository<Compose, Integer> {
    Optional<Compose> findByClub_IdClubAndEtudiant_IdUtilisateur(Integer idClub, Integer idEtudiant);
    List<Compose> findByClub_IdClubAndStatut(Integer idClub, String statut);
    List<Compose> findByClub_IdClub(Integer idClub);
}