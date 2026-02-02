package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.repositories.AnneeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AnneeService {

    @Autowired
    private AnneeRepository anneeRepository;

    public List<Annee> findAll() {
        return anneeRepository.findAll();
    }

    public Annee findById(Integer id) {
        return anneeRepository.findById(id).orElse(null);
    }

    public Annee save(Annee annee) {
        return anneeRepository.save(annee);
    }

    public void deleteById(Integer id) {
        anneeRepository.deleteById(id);
    }
}