package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Justificatif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JustificatifRepository extends JpaRepository<Justificatif, Integer> {
}
