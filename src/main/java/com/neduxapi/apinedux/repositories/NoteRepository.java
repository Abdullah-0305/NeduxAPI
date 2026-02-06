package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Notes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Notes, Integer> {
    List<Notes> findByEtudiant_IdUtilisateur(Integer idEtudiant);
}
