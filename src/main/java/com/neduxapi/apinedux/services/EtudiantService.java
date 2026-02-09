package com.neduxapi.apinedux.services;

import com.neduxapi.apinedux.entities.Admin;
import com.neduxapi.apinedux.entities.Etudiant;
import com.neduxapi.apinedux.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class EtudiantService {
    @Autowired
    private EtudiantRepository etudiantRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UtilisateurService utilisateurService;

    public Etudiant save(Etudiant etudiant) {
        if (etudiant.getIdUtilisateur() == null || utilisateurService.doitEtreHache(etudiant.getMotDePasse())) {
            etudiant.setMotDePasse(passwordEncoder.encode(etudiant.getMotDePasse()));
        }

        if (etudiant.getNumeroEtudiant() == null) {
            etudiant.setNumeroEtudiant("ETU-" + System.currentTimeMillis());
        }

        return etudiantRepository.save(etudiant);
    }

    public List<Etudiant> findAll() {
        return etudiantRepository.findAll();
    }

    public Etudiant findById(Integer id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        etudiantRepository.deleteById(id);
    }

    // --- MÉTIER : LISTES ÉLÈVES FILTRÉES ---

    /**
     * Liste tous les élèves d'un établissement (Filière)
     */
    public List<Etudiant> findByEtablissement(Integer idEtablissement) {
        return etudiantRepository.findByClasse_Etablissement_IdEtablissement(idEtablissement);
    }

    /**
     * Liste les élèves d'une classe précise au sein d'un établissement
     */
    public List<Etudiant> findByClasseAndEtablissement(Integer idClasse, Integer idEtablissement) {
        return etudiantRepository.findByClasse_IdClasseAndClasse_Etablissement_IdEtablissement(idClasse, idEtablissement);
    }
}
