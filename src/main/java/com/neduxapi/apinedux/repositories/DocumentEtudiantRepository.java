package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.DocumentEtudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentEtudiantRepository extends JpaRepository<DocumentEtudiant, Integer> {
    List<DocumentEtudiant> findByEtudiant_IdUtilisateur(Integer idEtudiant);
}