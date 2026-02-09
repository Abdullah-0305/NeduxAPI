package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.SOccupe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SOccupeRepository extends JpaRepository<SOccupe, Integer> {
    List<SOccupe> findByAdmin_IdUtilisateur(Integer idAdmin);
    List<SOccupe> findByFiliere_IdFiliere(Integer idFiliere);
}
