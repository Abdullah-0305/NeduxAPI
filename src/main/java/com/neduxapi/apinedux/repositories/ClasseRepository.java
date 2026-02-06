package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Classe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClasseRepository extends JpaRepository<Classe, Integer> {
    List<Classe> findByFiliere_IdFiliere(Integer idFiliere);
    List<Classe> findByAnnees_IdAnnee(Integer idAnnee);
}
