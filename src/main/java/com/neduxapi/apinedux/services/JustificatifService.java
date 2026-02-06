package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Justificatif;
import com.neduxapi.apinedux.repositories.JustificatifRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JustificatifService {

    @Autowired
    private JustificatifRepository justificatifRepository;

    public List<Justificatif> findAll() {
        return justificatifRepository.findAll();
    }

    public Justificatif findById(Integer id) {
        return justificatifRepository.findById(id).orElse(null);
    }

    public Justificatif save(Justificatif justificatif) {
        return justificatifRepository.save(justificatif);
    }

    public void deleteById(Integer id) {
        justificatifRepository.deleteById(id);
    }

    public List<Justificatif> findByEtudiant(Integer idEtu){
        return justificatifRepository.findByEtudiant_IdUtilisateur(idEtu);
    }

    public List<Justificatif> findByStatut(String statut){
        return justificatifRepository.findByStatut(statut);
    }
}
