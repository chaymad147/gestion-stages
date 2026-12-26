package com.iit.gestionstages.service;

import com.iit.gestionstages.entity.EtapeProgression;
import com.iit.gestionstages.entity.Observation;
import com.iit.gestionstages.entity.ReunionSuivi;
import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.repository.EtapeProgressionRepository;
import com.iit.gestionstages.repository.ObservationRepository;
import com.iit.gestionstages.repository.ReunionSuiviRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@Transactional
public class SuiviService {

    private final ReunionSuiviRepository reunionRepository;
    private final ObservationRepository observationRepository;
    private final EtapeProgressionRepository etapeRepository;
    private final StageService stageService;

    public SuiviService(ReunionSuiviRepository reunionRepository,
                        ObservationRepository observationRepository,
                        EtapeProgressionRepository etapeRepository,
                        StageService stageService) {
        this.reunionRepository = reunionRepository;
        this.observationRepository = observationRepository;
        this.etapeRepository = etapeRepository;
        this.stageService = stageService;
    }

    public void ajouterReunion(Long stageId, ReunionSuivi reunion) {
        Stage stage = stageService.findById(stageId);
        reunion.setStage(stage);
        reunionRepository.save(reunion);
    }

    public void supprimerReunion(Long reunionId) {
        reunionRepository.deleteById(reunionId);
    }

    public void ajouterObservation(Long stageId, Observation observation, String auteurNom) {
        Stage stage = stageService.findById(stageId);
        observation.setStage(stage);
        observation.setDateCreation(LocalDateTime.now());
        observation.setAuteurNom(auteurNom);
        observationRepository.save(observation);
    }

    public void basculerValidationEtape(Long etapeId) {
        EtapeProgression etape = etapeRepository.findById(etapeId)
                .orElseThrow(() -> new IllegalArgumentException("Étape introuvable : " + etapeId));
        boolean nouvelEtat = !etape.isValidee();
        etape.setValidee(nouvelEtat);
        etape.setDateValidation(nouvelEtat ? LocalDate.now() : null);
        etapeRepository.save(etape);
    }

    public void ajouterEtape(Long stageId, EtapeProgression etape) {
        Stage stage = stageService.findById(stageId);
        etape.setStage(stage);
        etapeRepository.save(etape);
    }
}
