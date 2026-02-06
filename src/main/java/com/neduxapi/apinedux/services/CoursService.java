package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Cours;
import com.neduxapi.apinedux.repositories.CoursRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursService {

    @Autowired
    private CoursRepository coursRepository;

    public List<Cours> findAll() {
        return coursRepository.findAll();
    }

    public Cours findById(Integer id) {
        return coursRepository.findById(id).orElse(null);
    }

    public Cours save(Cours cours) {
        return coursRepository.save(cours);
    }

    public void deleteById(Integer id) {
        coursRepository.deleteById(id);
    }

    public List<Cours> findByClasse(Integer idClasse){
        return coursRepository.findByClasse_IdClasse(idClasse);
    }

    public List<Cours> findByProf(Integer idProf){
        return coursRepository.findByProf_IdUtilisateur(idProf);
    }
}
