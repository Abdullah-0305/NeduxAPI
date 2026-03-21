package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.AbsenceResponseDTO;
import com.neduxapi.apinedux.dto.AssiduiteRequestDTO;
import com.neduxapi.apinedux.entities.Assiduite;
import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.repositories.AssiduiteRepository;
import com.neduxapi.apinedux.repositories.EtudiantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AssiduiteService {

    private final AssiduiteRepository assiduiteRepository;
    private final EtudiantRepository etudiantRepository;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    // --- CRUD DE BASE ---

    public Assiduite save(Assiduite a) {
        return assiduiteRepository.save(a);
    }

    @Transactional
    public Assiduite saveFromDTO(AssiduiteRequestDTO dto) {
        // 1. Validation du statut
        String statut = dto.getStatut();
        List<String> statutsAutorises = List.of("Non justifiée", "Justifiée", "En attente");

        if (!statutsAutorises.contains(statut)) {
            throw new IllegalArgumentException("Statut invalide. Les valeurs autorisées sont : " + statutsAutorises);
        }

        Assiduite a = new Assiduite();

        Etudiant etu = etudiantRepository.findById(dto.getIdEtudiant())
                .orElseThrow(() -> new RuntimeException("Étudiant introuvable"));

        a.setEtudiant(etu);
        a.setDateDebut(LocalDateTime.parse(dto.getDateDebut(), formatter));
        a.setDateFin(LocalDateTime.parse(dto.getDateFin(), formatter));
        a.setStatut(statut); // On utilise la valeur validée
        a.setMotif(dto.getMotif());

        return assiduiteRepository.save(a);
    }

    public List<Assiduite> findAll() { return assiduiteRepository.findAll(); }

    public Assiduite findById(Integer id) { return assiduiteRepository.findById(id).orElse(null); }

    public void deleteById(Integer id) { assiduiteRepository.deleteById(id); }

    // --- MÉTHODES DTO POUR LE FRONT (WPF) ---

    public List<AbsenceResponseDTO> listerToutesAbsencesDTO() {
        return assiduiteRepository.findAll()
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<AbsenceResponseDTO> listerAbsencesDTO(Integer idEtab) {
        return assiduiteRepository.findByEtudiant_Classe_Etablissement_IdEtablissement(idEtab)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<AbsenceResponseDTO> listerAbsencesParClasseDTO(Integer idClasse, Integer idEtab) {
        return assiduiteRepository.findByEtudiant_Classe_IdClasseAndEtudiant_Classe_Etablissement_IdEtablissement(idClasse, idEtab)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Transactional
    public AbsenceResponseDTO updateStatut(Integer id, String nouveauStatut) {
        // 1. On cherche l'absence
        Assiduite a = assiduiteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Absence introuvable avec l'ID : " + id));

        // 2. On met à jour uniquement le statut
        a.setStatut(nouveauStatut);

        if(nouveauStatut.equals("Justifiée")){
            a.getJustificatif().setDateValidation(LocalDate.now());
        }

        // 3. On sauvegarde
        Assiduite saved = assiduiteRepository.save(a);

        // 4. On renvoie le DTO pour que le front mette à jour sa liste
        return mapToDTO(saved);
    }

    public List<AbsenceResponseDTO> listerAbsencesParEtudiantDTO(Integer idEtudiant) {
        return assiduiteRepository.findByEtudiant_IdUtilisateurOrderByDateDebutDesc(idEtudiant)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Le mapper qui transforme l'entité complexe en objet plat pour le C#
    public AbsenceResponseDTO mapToDTO(Assiduite a) {
        AbsenceResponseDTO dto = new AbsenceResponseDTO();
        dto.setIdAbsence(a.getIdAssiduite());
        dto.setNomEtudiant(a.getEtudiant().getNom() + " " + a.getEtudiant().getPrenom());
        dto.setNomClasse(a.getEtudiant().getClasse().getNomClasse());

        dto.setDateDebut(a.getDateDebut() != null ? a.getDateDebut().format(formatter) : "");
        dto.setDateFin(a.getDateFin() != null ? a.getDateFin().format(formatter) : "");

        dto.setStatut(a.getStatut());
        dto.setMotif(a.getMotif());
        dto.setUrlJustificatif(a.getJustificatif() != null ? a.getJustificatif().getUrlDocument() : null);
        return dto;
    }
}