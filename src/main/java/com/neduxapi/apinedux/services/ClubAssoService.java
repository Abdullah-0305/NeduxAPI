package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.ClubResponseDTO;
import com.neduxapi.apinedux.entities.ClubAsso;
import com.neduxapi.apinedux.repositories.ClubAssoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClubAssoService {

    @Autowired
    private ClubAssoRepository clubAssoRepository;

    public List<ClubResponseDTO> findByEtablissement(Integer idEtab) {
        return clubAssoRepository.findByEtablissement_IdEtablissement(idEtab)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public ClubResponseDTO changeVisibility(Integer id, boolean status) {
        ClubAsso club = clubAssoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Club introuvable"));

        club.setEstPublic(status); // On force la valeur envoyée par le WPF
        return mapToDTO(clubAssoRepository.save(club));
    }

    public ClubAsso save(ClubAsso clubAsso) {
        return clubAssoRepository.save(clubAsso);
    }

    public void deleteById(Integer id) {
        clubAssoRepository.deleteById(id);
    }

    public ClubAsso findById(Integer id) {
        return clubAssoRepository.findById(id).orElse(null);
    }

    private ClubResponseDTO mapToDTO(ClubAsso club) {
        // 1. On définit la base de l'URL de ton serveur
        String baseUrl = "http://localhost:8080/imgClubs/";

        // 2. On gère l'image : si le champ est vide en base, on met une image par défaut
        String fileName = (club.getImagePath() != null && !club.getImagePath().isEmpty())
                ? club.getImagePath()
                : "default_club.png";

        // 3. On construit l'URL complète
        String fullImagePath = baseUrl + fileName;

        return new ClubResponseDTO(
                club.getIdClub(),
                club.getNomClub(),
                club.getDescription(),
                club.getResponsable(),
                fullImagePath, // C'est cette URL que le WPF va binder
                // Sécurité anti-Null pour le boolean
                Boolean.TRUE.equals(club.getEstPublic())
        );
    }
}