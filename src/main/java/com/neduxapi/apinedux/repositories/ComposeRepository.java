package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Compose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComposeRepository extends JpaRepository<Compose, Integer> {
    // Retrouve tous les membres d'un club
    List<Compose> findByClub_IdClub(Integer idClub);

    // Retrouve tous les clubs auxquels un étudiant a adhéré
    List<Compose> findByEtudiant_IdUtilisateur(Integer idEtudiant);

    Integer id(Integer id);
}
