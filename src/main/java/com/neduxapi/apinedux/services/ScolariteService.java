package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.dto.*;
import com.neduxapi.apinedux.entities.*;
import com.neduxapi.apinedux.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ScolariteService {

    private final NotesRepository notesRepository;
    private final EvalueRepository evalueRepository;
    private final EtudiantRepository etudiantRepository;
    private final RessourcesRepository ressourcesRepository;

    // --- CÔTÉ DESKTOP : SAISIE UNITAIRE ---
    @Transactional
    public void enregistrerNoteIndividuelle(SaisieNoteDTO dto) {
        // 1. On cherche si le devoir existe déjà, sinon on le crée
        Notes devoir = notesRepository.findByNomDevoir(dto.nomDevoir())
                .orElseGet(() -> {
                    Notes n = new Notes();
                    n.setNomDevoir(dto.nomDevoir());
                    n.setTypeEvaluation(dto.typeEvaluation());
                    n.setNoteMax(dto.noteMax());
                    n.setCoefficient(dto.coeffDevoir());
                    n.setDateSaisie(LocalDate.now());
                    return notesRepository.save(n);
                });

        // 2. On crée la note de l'élève (Evalue)
        Evalue eval = new Evalue();
        eval.setNote(dto.noteObtenue());
        eval.setAppreciation(dto.appreciation());
        eval.setSemestre(dto.semestre());
        eval.setDateEvaluation(LocalDate.now());
        eval.setCoefficient(devoir.getCoefficient()); // On prend le coeff du devoir par défaut

        // Liaisons
        eval.setNotesGenerale(devoir);
        eval.setEtudiant(etudiantRepository.findById(dto.idEtudiant()).orElseThrow());
        eval.setRessource(ressourcesRepository.findById(dto.idRessource()).orElseThrow());

        evalueRepository.save(eval);
    }

    // --- CÔTÉ MOBILE/PDF : CALCUL BULLETIN ---
    public List<MoyenneMatiereDTO> genererBulletin(Integer idEtudiant, Integer semestre) {
        List<Evalue> evaluations = evalueRepository.findByEtudiant_IdUtilisateurAndSemestre(idEtudiant, semestre);

        // On groupe les notes par Ressource (Matière)
        Map<Ressources, List<Evalue>> parMatiere = evaluations.stream()
                .collect(Collectors.groupingBy(Evalue::getRessource));

        List<MoyenneMatiereDTO> bulletin = new ArrayList<>();

        for (Map.Entry<Ressources, List<Evalue>> entry : parMatiere.entrySet()) {
            Ressources res = entry.getKey();
            List<Evalue> notes = entry.getValue();

            // Calcul Moyenne Pondérée de la matière : Σ(note * coeffDevoir) / Σ(coeffDevoir)
            double sommePoints = 0;
            double sommeCoeffs = 0;
            List<NoteMobileDTO> details = new ArrayList<>();

            for (Evalue e : notes) {
                double c = e.getNotesGenerale().getCoefficient();
                sommePoints += (e.getNote() * c);
                sommeCoeffs += c;

                details.add(new NoteMobileDTO(
                        e.getNotesGenerale().getNomDevoir(),
                        e.getNote(),
                        e.getNotesGenerale().getNoteMax(),
                        c,
                        e.getAppreciation(),
                        e.getDateEvaluation()
                ));
            }

            double moyenneMatiere = sommeCoeffs > 0 ? sommePoints / sommeCoeffs : 0;
            bulletin.add(new MoyenneMatiereDTO(res.getTitre(), moyenneMatiere, res.getCoefficient(), details));
        }

        return bulletin;
    }
}