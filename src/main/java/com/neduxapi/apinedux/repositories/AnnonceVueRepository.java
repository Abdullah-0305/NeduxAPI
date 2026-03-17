package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.AnnonceVue;
import com.neduxapi.apinedux.entities.Annonces;
import com.neduxapi.apinedux.entities.Utilisateur;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AnnonceVueRepository extends JpaRepository<AnnonceVue, Long> {

    /**
     * Vérifie si un utilisateur spécifique a déjà lu une annonce précise.
     * Utile pour remplir le booléen 'IsRead' de ton MessageItem C#.
     */
    boolean existsByAnnonceAndUtilisateur(Annonces annonce, Utilisateur utilisateur);

    /**
     * Optionnel : récupérer le détail d'une lecture.
     */
    Optional<AnnonceVue> findByAnnonceAndUtilisateur(Annonces annonce, Utilisateur utilisateur);

    @Modifying
    @Transactional
    void deleteByAnnonceAndUtilisateur(Annonces annonce, Utilisateur utilisateur);
}