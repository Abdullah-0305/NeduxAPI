package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.ClubAsso;
import com.neduxapi.apinedux.repositories.ClubAssoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClubAssoService {

    @Autowired
    private ClubAssoRepository clubAssoRepository;

    public List<ClubAsso> findAll() {
        return clubAssoRepository.findAll();
    }

    public ClubAsso findById(Integer id) {
        return clubAssoRepository.findById(id).orElse(null);
    }

    public ClubAsso save(ClubAsso clubAsso) {
        return clubAssoRepository.save(clubAsso);
    }

    public void deleteById(Integer id) {
        clubAssoRepository.deleteById(id);
    }

    public List<ClubAsso> findByThematique(String theme){
        return clubAssoRepository.findByThematiqueContainingIgnoreCase(theme);
    }
}
