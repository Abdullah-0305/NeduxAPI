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
        return new ClubResponseDTO(
                club.getIdClub(),
                club.getNomClub(),
                club.getDescription(),
                club.getResponsable(),
                club.getImagePath(),
                // Utilise Boolean.TRUE.equals() pour éviter le NullPointerException
                Boolean.TRUE.equals(club.getEstPublic())
        );
    }
}