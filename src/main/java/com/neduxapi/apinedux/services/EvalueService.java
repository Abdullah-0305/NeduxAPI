package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Evalue;
import com.neduxapi.apinedux.repositories.EvalueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvalueService {

    @Autowired
    private EvalueRepository evalueRepository;

    public List<Evalue> findAll() {
        return evalueRepository.findAll();
    }

    public Evalue findById(Integer id) {
        return evalueRepository.findById(id).orElse(null);
    }

    public Evalue save(Evalue evalue) {
        return evalueRepository.save(evalue);
    }

    public void deleteById(Integer id) {
        evalueRepository.deleteById(id);
    }

    public List<Evalue> findByEtudiant(Integer idEtu){
        return evalueRepository.findByEtudiant_IdUtilisateur(idEtu);
    }

    public List<Evalue> findByRessource(Integer idRessource){
        return evalueRepository.findByRessource_IdRessource(idRessource);
    }
}
