package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.FichierRessource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FichierRepository extends JpaRepository<FichierRessource, Integer> {

    // Utile pour lister les fichiers d'un dossier
    List<FichierRessource> findByDossier_IdDossier(Integer idDossier);

    // Utile pour lister tous les fichiers d'une ressource (recherche globale)
    List<FichierRessource> findByRessource_IdRessources(Integer idRessource);
}