package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.DossierRessource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DossierRepository extends JpaRepository<DossierRessource, Integer> {

    // 1. Récupérer TOUS les dossiers d'une ressource (indispensable pour reconstruire l'arbre en RAM)
    List<DossierRessource> findByRessource_IdRessources(Integer idRessource);

    // 2. Récupérer uniquement la racine (dossiers sans parent)
    List<DossierRessource> findByRessource_IdRessourcesAndParentIsNull(Integer idRessource);

    // 3. Récupérer les enfants directs d'un dossier
    List<DossierRessource> findByParent_IdDossier(Integer idParent);
}