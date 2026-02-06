package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Annee;
import com.neduxapi.apinedux.entities.Notes;
import com.neduxapi.apinedux.repositories.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotesService {

    @Autowired
    private NoteRepository noteRepository;

    public List<Notes> findAll() {
        return noteRepository.findAll();
    }

    public Notes findById(Integer id) {
        return noteRepository.findById(id).orElse(null);
    }

    public Notes save(Notes notes) {
        return noteRepository.save(notes);
    }

    public void deleteById(Integer id) {
        noteRepository.deleteById(id);
    }

    public List<Notes> findByEtudiant(Integer idEtu){
        return noteRepository.findByEtudiant_IdUtilisateur(idEtu);
    }
}
