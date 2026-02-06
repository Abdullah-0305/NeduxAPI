package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.entities.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Integer> {
    List<Admin> findByDepartementIgnoreCase(String departement);
}
