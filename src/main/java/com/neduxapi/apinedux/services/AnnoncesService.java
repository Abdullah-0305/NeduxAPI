package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.AnnonceRequestDTO;
import com.neduxapi.apinedux.dto.AnnonceResponseDTO;
import com.neduxapi.apinedux.entities.Annonces;
import com.neduxapi.apinedux.repositories.AdminRepository;
import com.neduxapi.apinedux.repositories.AnnoncesRepository;
import com.neduxapi.apinedux.repositories.EtablissementRepository;
import com.neduxapi.apinedux.repositories.ProfRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AnnoncesService {

    private final AnnoncesRepository annoncesRepository;
    private final AdminRepository adminRepository;
    private final ProfRepository profRepository;
    private final EtablissementRepository etablissementRepository;

    // --- CÔTÉ MOBILE (Étudiant) ---
    public List<AnnonceResponseDTO> listerPourEtudiant(String classeId, Integer idEtablissement) {
        return annoncesRepository.findAnnoncesPourEtudiant(classeId, idEtablissement)
                .stream().map(this::toResponseDTO).toList();
    }

    // --- CÔTÉ DESKTOP (Filtrage selon le rôle) ---
    public List<AnnonceResponseDTO> listerPourDesktop(Integer userId, String role, Integer idEtablissement) {
        List<Annonces> resultats;

        if ("ADMIN".equalsIgnoreCase(role)) {
            // L'admin voit ABSOLUMENT TOUT l'historique de l'établissement
            resultats = annoncesRepository.findByEtablissement_IdEtablissementOrderByDatePublicationDesc(idEtablissement);
        } else {
            // Le Prof voit : "TOUS" + "PROF" + Celles qu'il a lui-même créées
            resultats = annoncesRepository.findAnnoncesPourProf(userId, idEtablissement);
        }

        return resultats.stream().map(this::toResponseDTO).toList();
    }

    public AnnonceResponseDTO findById(Integer id) {
        Annonces annonce = annoncesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Annonce non trouvée avec l'ID : " + id));
        return toResponseDTO(annonce);
    }

    public AnnonceResponseDTO creerAnnonce(AnnonceRequestDTO dto) {
        Annonces annonce = new Annonces();
        annonce.setTitre(dto.titre());
        annonce.setContenu(dto.contenu());
        annonce.setDatePublication(LocalDateTime.now());
        annonce.setDateExpiration(dto.dateExpiration());
        annonce.setPriorite(dto.priorite());
        annonce.setCible(dto.cible());

        // Liaison obligatoire à l'établissement
        annonce.setEtablissement(etablissementRepository.findById(dto.idEtablissement())
                .orElseThrow(() -> new RuntimeException("Établissement introuvable")));

        if ("ADMIN".equalsIgnoreCase(dto.typeAuteur())) {
            annonce.setAdmin(adminRepository.findById(dto.idAuteur()).orElse(null));
        } else {
            annonce.setProf(profRepository.findById(dto.idAuteur()).orElse(null));
        }

        return toResponseDTO(annoncesRepository.save(annonce));
    }

    public void supprimer(Integer id) {
        annoncesRepository.deleteById(id);
    }

    private AnnonceResponseDTO toResponseDTO(Annonces annonce) {
        String sender = "Administration";
        if (annonce.getProf() != null) {
            sender = "M./Mme " + annonce.getProf().getNom();
        } else if (annonce.getAdmin() != null) {
            sender = "Admin: " + annonce.getAdmin().getNom();
        }

        String audience = switch (annonce.getCible()) {
            case "TOUS" -> "Tout le monde";
            case "PROF" -> "Professeurs";
            case "ETUDIANT" -> "Élèves";
            default -> "Classe : " + annonce.getCible();
        };

        return new AnnonceResponseDTO(
                annonce.getIdAnnonce(),
                annonce.getTitre(),
                annonce.getContenu(),
                sender,
                annonce.getDatePublication(),
                audience,
                annonce.getPriorite(),
                false
        );
    }
}