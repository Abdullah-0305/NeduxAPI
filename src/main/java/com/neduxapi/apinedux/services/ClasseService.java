package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Classe;
import com.neduxapi.apinedux.repositories.ClasseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClasseService {

    @Autowired
    private ClasseRepository classeRepository;

    public List<Classe> findAll() {
        return classeRepository.findAll();
    }

    public Classe findById(Integer id) {
        return classeRepository.findById(id).orElse(null);
    }

    public Classe save(Classe classe) {
        return classeRepository.save(classe);
    }

    public void deleteById(Integer id) {
        classeRepository.deleteById(id);
    }

    public List<Classe> findByFiliere(Integer idFiliere){
        return classeRepository.findByFiliere_IdFiliere(idFiliere);
    }

    public List<Classe> findByAnnee(Integer idAnnee){
        return classeRepository.findByAnnees_IdAnnee(idAnnee);
    }
}
