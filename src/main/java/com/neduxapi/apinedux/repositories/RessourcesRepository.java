package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Ressources;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RessourcesRepository extends JpaRepository<Ressources, Integer> {
    // Lister les matières d'une filière spécifique
    List<Ressources> findByFiliere_IdFiliere(Integer idFiliere);
}
