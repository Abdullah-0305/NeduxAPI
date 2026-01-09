package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.SOccupe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SOccupeRepository extends JpaRepository<SOccupe, Integer> {
}
