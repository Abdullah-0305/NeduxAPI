package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.ClubAsso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClubAssoRepository extends JpaRepository<ClubAsso, Integer> {
}
