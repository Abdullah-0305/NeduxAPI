package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Integer> {
    // Utile pour la connexion si on cherche par le pseudo hérité d'Utilisateur
    Optional<Admin> findByNomUtilisateur(String nomUtilisateur);
}