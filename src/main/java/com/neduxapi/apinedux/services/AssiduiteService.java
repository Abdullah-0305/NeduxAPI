package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Assiduite;
import com.neduxapi.apinedux.entities.Justificatif;
import com.neduxapi.apinedux.repositories.AssiduiteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AssiduiteService {

    private final AssiduiteRepository assiduiteRepository;

    // --- CRUD DE BASE ---
    public Assiduite creer(Assiduite a) { return assiduiteRepository.save(a); }
    public List<Assiduite> listerTout() { return assiduiteRepository.findAll(); }
    public Assiduite obtenirParId(Integer id) { return assiduiteRepository.findById(id).orElse(null); }
    public void supprimer(Integer id) { assiduiteRepository.deleteById(id); }
}