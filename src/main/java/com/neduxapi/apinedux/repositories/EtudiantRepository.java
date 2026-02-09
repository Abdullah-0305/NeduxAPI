package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {
    // Pour filtrer les élèves par classe (besoin Desktop)
    List<Etudiant> findByClasse_IdClasse(Integer idClasse);

    // Pour la recherche rapide par numéro d'étudiant
    Etudiant findByNumeroEtudiant(String numeroEtudiant);
}