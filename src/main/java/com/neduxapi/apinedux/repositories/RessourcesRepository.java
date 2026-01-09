package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Ressources;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RessourcesRepository extends JpaRepository<Ressources, Integer> {
}
