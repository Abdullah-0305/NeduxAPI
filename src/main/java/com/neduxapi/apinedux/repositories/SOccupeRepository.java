package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.SOccupe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SOccupeRepository extends JpaRepository<SOccupe, Integer> {
    // Retrouver tout ce qu'un admin a fait
    List<SOccupe> findByAdmin_IdUtilisateur(Integer idAdmin);

    // Retrouver tous les admins passés sur une filière
    List<SOccupe> findByFiliere_IdFiliere(Integer idFiliere);
}
