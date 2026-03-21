package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.DossierRessource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DossierRepository extends JpaRepository<DossierRessource, Integer> {

    // Utile pour récupérer la racine (les dossiers qui n'ont pas de parent)
    List<DossierRessource> findByRessource_IdRessourcesAndParentIsNull(Integer idRessource);

    // Utile pour récupérer les sous-dossiers d'un dossier spécifique
    List<DossierRessource> findByParent_IdDossier(Integer idParent);
}