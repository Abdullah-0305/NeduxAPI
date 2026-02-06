package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Compose;
import com.neduxapi.apinedux.repositories.ComposeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComposeService {

    @Autowired
    private ComposeRepository composeRepository;

    public List<Compose> findAll() {
        return composeRepository.findAll();
    }

    public Compose findById(Integer id) {
        return composeRepository.findById(id).orElse(null);
    }

    public Compose save(Compose compose) {
        return composeRepository.save(compose);
    }

    public void deleteById(Integer id) {
        composeRepository.deleteById(id);
    }

    public List<Compose> findByClub(Integer idClub){
        return composeRepository.findByClub_IdClub(idClub);
    }

    public List<Compose> findByEtudiant(Integer idEtu){
        return composeRepository.findByEtudiant_IdUtilisateur(idEtu);
    }
}
