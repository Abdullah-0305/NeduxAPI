package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.ControleItemDTO;
import com.neduxapi.apinedux.dto.NoteItemDTO;
import com.neduxapi.apinedux.entities.Classe;
import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.entities.Evalue;
import com.neduxapi.apinedux.entities.Notes;
import com.neduxapi.apinedux.repositories.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotesService {
    private final NotesRepository notesRepository;
    private final EtudiantRepository etudiantRepository;
    private final ClasseRepository classeRepository;
    private final RessourcesRepository ressourcesRepository;
    private final EvalueRepository evalueRepository;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // --- LECTURE ---

    public List<ControleItemDTO> getControles(Integer idProf) {
        return notesRepository.findByProfesseurId(idProf)
                .stream().map(this::mapToControleDTO).collect(Collectors.toList());
    }

    public List<ControleItemDTO> getControlesByRessource(Integer idRessource) {
        return notesRepository.findByRessource_IdRessources(idRessource)
                .stream().map(this::mapToControleDTO).collect(Collectors.toList());
    }

    // --- ACTIONS CONTROLES ---

    @Transactional
    public ControleItemDTO addControle(ControleItemDTO dto) {
        Notes n = new Notes();
        n.setNomDevoir(dto.getTitre());
        n.setCoefficient(dto.getCoefficient());
        n.setNoteMax(dto.getNoteSur());
        n.setDateSaisie(LocalDate.parse(dto.getDate(), formatter));
        n.setRessource(ressourcesRepository.findById(dto.getIdRessource()).orElseThrow());
        n.setClasse(classeRepository.findById(dto.getIdClasse()).orElseThrow());
        n.setEvaluationsEtudiants(new ArrayList<>());
        n.setAppreciation(dto.getAppreciation() == null ? null : dto.getAppreciation());

        // 1. Sauvegarde du contrôle
        Notes saved = notesRepository.save(n);

        // 2. Génération automatique des NoteItems (Evalue) pour chaque élève de la classe
        List<Etudiant> promo = etudiantRepository.findByClasse_IdClasse(dto.getIdClasse());
        for (Etudiant etu : promo) {
            Evalue eval = new Evalue();
            eval.setEtudiant(etu);
            eval.setNotesGenerale(saved);
            eval.setNote(null); // Initialement vide
            evalueRepository.save(eval);
            saved.getEvaluationsEtudiants().add(eval);
        }

        return mapToControleDTO(saved);
    }

    @Transactional
    public void updateControle(ControleItemDTO dto) {
        // 1. On récupère le contrôle existant
        Notes n = notesRepository.findById(dto.getIdControle())
                .orElseThrow(() -> new RuntimeException("Contrôle introuvable"));

        // 2. Mise à jour des champs simples
        n.setNomDevoir(dto.getTitre());
        n.setCoefficient(dto.getCoefficient());
        n.setNoteMax(dto.getNoteSur());
        n.setDateSaisie(LocalDate.parse(dto.getDate(), formatter));
        n.setAppreciation(dto.getAppreciation());

        // 3. Changement de classe : Utilise findById plutôt que getReference
        // pour forcer Hibernate à bien voir le changement d'état
        Classe nouvelleClasse = classeRepository.findById(dto.getIdClasse())
                .orElseThrow(() -> new RuntimeException("Nouvelle classe introuvable"));

        n.setClasse(nouvelleClasse);

        // 4. Sauvegarde
        notesRepository.save(n);

        // Note : Comme on est en @Transactional, le save est même parfois optionnel,
        // mais il est plus sûr de le laisser ici.
    }

    @Transactional
    public void deleteControle(Integer idControle) {
        // Le CascadeType.ALL dans l'entité Notes s'occupera de supprimer les lignes Evalue
        notesRepository.deleteById(idControle);
    }

    // --- ACTIONS NOTES (VALEURS) ---

    @Transactional
    public void saveNotes(Integer idControle, List<NoteItemDTO> notesDto) {
        for (NoteItemDTO item : notesDto) {
            Evalue eval = evalueRepository.findById(item.getIdNote())
                    .orElseThrow(() -> new RuntimeException("Ligne de note " + item.getIdNote() + " introuvable"));

            // On met à jour la valeur numérique (Double)
            eval.setNote(item.getValeur());
            evalueRepository.save(eval);
        }
    }

    // --- MAPPERS ---

    private ControleItemDTO mapToControleDTO(Notes n) {
        ControleItemDTO dto = new ControleItemDTO();
        dto.setIdControle(n.getIdNote());
        dto.setTitre(n.getNomDevoir());
        dto.setIdRessource(n.getRessource().getIdRessources());
        dto.setNomRessource(n.getRessource().getTitre());
        dto.setIdClasse(n.getClasse().getIdClasse());
        dto.setNomClasse(n.getClasse().getNomClasse());
        dto.setCoefficient(n.getCoefficient());
        dto.setNoteSur(n.getNoteMax());
        dto.setDate(n.getDateSaisie().format(formatter));
        dto.setAppreciation(n.getAppreciation() == null ? null : n.getAppreciation());

        if (n.getEvaluationsEtudiants() != null) {
            dto.setNotes(n.getEvaluationsEtudiants().stream()
                    .map(this::mapToNoteItemDTO).collect(Collectors.toList()));
        } else {
            dto.setNotes(new ArrayList<>());
        }
        return dto;
    }

    private NoteItemDTO mapToNoteItemDTO(Evalue e) {
        NoteItemDTO dto = new NoteItemDTO();
        dto.setIdNote(e.getIdEvalue());
        dto.setIdControle(e.getNotesGenerale().getIdNote());
        dto.setIdEtudiant(e.getEtudiant().getIdUtilisateur());
        dto.setNomEtudiant(e.getEtudiant().getNom() + " " + e.getEtudiant().getPrenom());
        dto.setValeur(e.getNote());
        return dto;
    }
}
