package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Annonces;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnoncesRepository extends JpaRepository<Annonces, Integer> {
    // Récupérer les annonces pour tout le monde ou une cible spécifique (ex: "BUT1", "TOUS")
    List<Annonces> findByCibleInOrderByDatePublicationDesc(List<String> cibles);

    // Pour l'admin : voir les annonces qu'il a postées
    List<Annonces> findByAdmin_IdUtilisateur(Integer idAdmin);
}