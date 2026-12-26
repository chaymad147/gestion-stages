package com.iit.gestionstages.service;

import com.iit.gestionstages.entity.*;
import com.iit.gestionstages.repository.EtapeProgressionRepository;
import com.iit.gestionstages.repository.StageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class StageService {

    private final StageRepository stageRepository;
    private final EtapeProgressionRepository etapeRepository;

    public StageService(StageRepository stageRepository, EtapeProgressionRepository etapeRepository) {
        this.stageRepository = stageRepository;
        this.etapeRepository = etapeRepository;
    }

    public List<Stage> findAll() {
        return stageRepository.findAll();
    }

    public Stage findById(Long id) {
        return stageRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Stage introuvable : " + id));
    }

    public List<Stage> findByEnseignant(Long enseignantId) {
        return stageRepository.findByEnseignantId(enseignantId);
    }

    public Optional<Stage> findLatestByEtudiant(Long etudiantId) {
        return stageRepository.findFirstByEtudiantIdOrderByDateDebutDesc(etudiantId);
    }

    public Stage save(Stage stage) {
        boolean isNew = (stage.getId() == null);
        Stage saved = stageRepository.save(stage);
        if (isNew && saved.getEtapes().isEmpty()) {
            etapeRepository.save(new EtapeProgression("Cahier des charges", "Analyse des besoins et architecture", 1, saved));
            etapeRepository.save(new EtapeProgression("Conception & Modélisation", "Diagrammes UML et modèle de données", 2, saved));
            etapeRepository.save(new EtapeProgression("Développement", "Implémentation des fonctionnalités principales", 3, saved));
            etapeRepository.save(new EtapeProgression("Tests & Soutenance", "Validation finale et dépôt du rapport", 4, saved));
        }
        return saved;
    }

    public void declarerAvancement(Long stageId, int pourcentage, String noteAvancement) {
        Stage stage = findById(stageId);
        stage.setPourcentageAvancement(Math.max(0, Math.min(100, pourcentage)));
        stage.setNoteAvancement(noteAvancement);
        if (pourcentage > 0 && stage.getStatut() == StatutStage.EN_ATTENTE) {
            stage.setStatut(StatutStage.EN_COURS);
        }
        stageRepository.save(stage);
    }

    public void deposerLivrable(Long stageId, String livrableTitre, String livrableUrl) {
        Stage stage = findById(stageId);
        stage.setLivrableTitre(livrableTitre);
        stage.setLivrableUrl(livrableUrl);
        stageRepository.save(stage);
    }

    public void deleteById(Long id) {
        stageRepository.deleteById(id);
    }

    public Map<StatutStage, Long> getStatistiquesParStatut() {
        Map<StatutStage, Long> stats = new EnumMap<>(StatutStage.class);
        for (StatutStage statut : StatutStage.values()) {
            stats.put(statut, stageRepository.countByStatut(statut));
        }
        return stats;
    }

    public double getAvancementMoyen() {
        List<Stage> stages = stageRepository.findAll();
        if (stages.isEmpty()) {
            return 0.0;
        }
        return stages.stream().mapToInt(Stage::getPourcentageAvancement).average().orElse(0.0);
    }
}
