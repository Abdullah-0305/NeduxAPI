package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Compose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComposeRepository extends JpaRepository<Compose, Integer> {
}
