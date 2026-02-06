package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.SOccupe;
import com.neduxapi.apinedux.repositories.SOccupeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SOccupeService {

    @Autowired
    private SOccupeRepository sOccupeRepository;

    public List<SOccupe> findAll() {
        return sOccupeRepository.findAll();
    }

    public SOccupe findById(Integer id) {
        return sOccupeRepository.findById(id).orElse(null);
    }

    public SOccupe save(SOccupe sOccupe) {
        return sOccupeRepository.save(sOccupe);
    }

    public void deleteById(Integer id) {
        sOccupeRepository.deleteById(id);
    }

    public List<SOccupe> findByAdmin(Integer idAdmin){
        return sOccupeRepository.findByAdmin_IdUtilisateur(idAdmin);
    }

    public List<SOccupe> findByFiliere(Integer idFiliere){
        return sOccupeRepository.findByFiliere_IdFiliere(idFiliere);
    }
}
