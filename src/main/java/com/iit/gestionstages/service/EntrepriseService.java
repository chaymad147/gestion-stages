package com.iit.gestionstages.service;

import com.iit.gestionstages.entity.Entreprise;
import com.iit.gestionstages.repository.EntrepriseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EntrepriseService {

    private final EntrepriseRepository entrepriseRepository;

    public EntrepriseService(EntrepriseRepository entrepriseRepository) {
        this.entrepriseRepository = entrepriseRepository;
    }

    public List<Entreprise> findAll() {
        return entrepriseRepository.findAll();
    }

    public Entreprise findById(Long id) {
        return entrepriseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Entreprise introuvable : " + id));
    }

    public Entreprise save(Entreprise entreprise) {
        return entrepriseRepository.save(entreprise);
    }

    public void deleteById(Long id) {
        entrepriseRepository.deleteById(id);
    }
}
