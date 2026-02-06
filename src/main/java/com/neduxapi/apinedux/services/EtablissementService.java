package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Etablissement;
import com.neduxapi.apinedux.repositories.EtablissementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EtablissementService {

    @Autowired
    private EtablissementRepository etablissementRepository;

    /**
     * Récupérer tous les établissements
     */
    public List<Etablissement> findAll() {
        return etablissementRepository.findAll();
    }

    /**
     * Trouver un établissement par son ID technique
     */
    public Etablissement findById(Integer id) {
        return etablissementRepository.findById(id).orElse(null);
    }

    /**
     * Trouver un établissement par son code unique (ex: EST-2026)
     * Utile pour l'affichage des détails après vérification du code
     */
    public Optional<Etablissement> findByCode(String code) {
        return etablissementRepository.findByCodeEtablissement(code);
    }

    /**
     * Vérifier si un code existe (utilisé dans AuthController)
     */
    public boolean existsByCode(String code) {
        return etablissementRepository.existsByCodeEtablissement(code);
    }

    /**
     * Sauvegarder ou mettre à jour un établissement
     */
    public Etablissement save(Etablissement etablissement) {
        return etablissementRepository.save(etablissement);
    }

    /**
     * Supprimer un établissement
     */
    public void deleteById(Integer id) {
        etablissementRepository.deleteById(id);
    }
}