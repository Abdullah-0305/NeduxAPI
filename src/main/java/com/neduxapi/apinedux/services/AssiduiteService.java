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

    // --- MÉTIER : FILTRAGE DES ABSENCES ---

    /**
     * Récupère toutes les absences au sein d'un établissement (Filière)
     */
    public List<Assiduite> listerParEtablissement(Integer idEtablissement) {
        return assiduiteRepository.findByEtudiant_Classe_Etablissement_IdEtablissement(idEtablissement);
    }

    /**
     * Récupère les absences filtrées par classe et par établissement
     */
    public List<Assiduite> listerParClasseEtEtablissement(Integer idClasse, Integer idEtablissement) {
        return assiduiteRepository.findByEtudiant_Classe_IdClasseAndEtudiant_Classe_Etablissement_IdEtablissement(idClasse, idEtablissement);
    }
}