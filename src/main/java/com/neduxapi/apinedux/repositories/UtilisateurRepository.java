package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {
    // Pour l'authentification
    Optional<Utilisateur> findByNomUtilisateur(String nomUtilisateur);
    Optional<Utilisateur> findByMail(String mail);

    boolean existsByNomUtilisateur(String nomUtilisateur);
}