package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Evalue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EvalueRepository extends JpaRepository<Evalue, Integer> {
}
