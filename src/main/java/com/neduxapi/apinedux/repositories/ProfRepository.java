package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Prof;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfRepository extends JpaRepository<Prof, Integer> {
}
