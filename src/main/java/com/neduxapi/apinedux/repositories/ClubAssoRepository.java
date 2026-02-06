package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.ClubAsso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClubAssoRepository extends JpaRepository<ClubAsso, Integer> {
    public List<ClubAsso> findByThematiqueContainingIgnoreCase(String theme);
}
