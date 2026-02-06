package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annonces;
import com.neduxapi.apinedux.entities.Assiduite;
import com.neduxapi.apinedux.repositories.AssiduiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssiduiteService {

    @Autowired
    private AssiduiteRepository assiduiteRepository;

    public List<Assiduite> findAll() { return  assiduiteRepository.findAll(); }

    public  Assiduite findById(Integer id) { return  assiduiteRepository.findById(id).orElse(null); }

    public Assiduite save(Assiduite assiduite) {
        return assiduiteRepository.save(assiduite);
    }

    public void deleteById(Integer id) {
        assiduiteRepository.deleteById(id);
    }

    public List<Assiduite> findByEtudiant(Integer idEtu){
        return assiduiteRepository.findByEtudiant_IdUtilisateur(idEtu);
    }

    public List<Assiduite> findNonJustifiees(){
        return assiduiteRepository.findByJustifieeFalse();
    }
}
