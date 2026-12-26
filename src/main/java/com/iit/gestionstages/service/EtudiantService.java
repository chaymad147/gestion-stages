package com.iit.gestionstages.service;

import com.iit.gestionstages.entity.Enseignant;
import com.iit.gestionstages.entity.Etudiant;
import com.iit.gestionstages.repository.EnseignantRepository;
import com.iit.gestionstages.repository.EtudiantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final EnseignantRepository enseignantRepository;

    public EtudiantService(EtudiantRepository etudiantRepository, EnseignantRepository enseignantRepository) {
        this.etudiantRepository = etudiantRepository;
        this.enseignantRepository = enseignantRepository;
    }

    public List<Etudiant> findAll() {
        return etudiantRepository.findAll();
    }

    public Etudiant findById(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Étudiant introuvable : " + id));
    }

    public List<Etudiant> findByEncadrant(Long enseignantId) {
        return etudiantRepository.findByEncadrantId(enseignantId);
    }

    public Etudiant save(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    public void affecterEncadrant(Long etudiantId, Long enseignantId) {
        Etudiant etudiant = findById(etudiantId);
        if (enseignantId == null) {
            etudiant.setEncadrant(null);
        } else {
            Enseignant enseignant = enseignantRepository.findById(enseignantId)
                    .orElseThrow(() -> new IllegalArgumentException("Enseignant introuvable : " + enseignantId));
            etudiant.setEncadrant(enseignant);
        }
        etudiantRepository.save(etudiant);
    }

    public void deleteById(Long id) {
        etudiantRepository.deleteById(id);
    }
}
