package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Salle;
import com.neduxapi.apinedux.repositories.SalleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class SalleService {

    @Autowired
    private SalleRepository salleRepository;

    public List<Salle> findAll() {
        return salleRepository.findAll();
    }

    public Salle findById(Integer id) {
        return salleRepository.findById(id).orElse(null);
    }

    public Salle save(Salle salle) {
        return salleRepository.save(salle);
    }

    public void deleteById(Integer id) {
        salleRepository.deleteById(id);
    }

    public List<Salle> findAvailable(LocalDate date, LocalTime start, LocalTime end) {
        return salleRepository.findAvailableRooms(date, start, end);
    }
}
