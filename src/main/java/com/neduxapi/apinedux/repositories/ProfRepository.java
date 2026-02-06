package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Prof;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfRepository extends JpaRepository<Prof, Integer> {
    List<Prof> findBySpecialiteContainingIgnoreCase(String specialite);
}
