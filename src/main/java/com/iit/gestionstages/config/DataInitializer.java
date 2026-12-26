package com.iit.gestionstages.config;

import com.iit.gestionstages.entity.*;
import com.iit.gestionstages.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final EnseignantRepository enseignantRepository;
    private final EtudiantRepository etudiantRepository;
    private final EntrepriseRepository entrepriseRepository;
    private final StageRepository stageRepository;
    private final EtapeProgressionRepository etapeRepository;
    private final ReunionSuiviRepository reunionRepository;
    private final ObservationRepository observationRepository;

    public DataInitializer(EnseignantRepository enseignantRepository,
                           EtudiantRepository etudiantRepository,
                           EntrepriseRepository entrepriseRepository,
                           StageRepository stageRepository,
                           EtapeProgressionRepository etapeRepository,
                           ReunionSuiviRepository reunionRepository,
                           ObservationRepository observationRepository) {
        this.enseignantRepository = enseignantRepository;
        this.etudiantRepository = etudiantRepository;
        this.entrepriseRepository = entrepriseRepository;
        this.stageRepository = stageRepository;
        this.etapeRepository = etapeRepository;
        this.reunionRepository = reunionRepository;
        this.observationRepository = observationRepository;
    }

    @Override
    public void run(String... args) {
        if (enseignantRepository.count() > 0) {
            return;
        }

        Enseignant ens1 = enseignantRepository.save(new Enseignant(
                "Zayani", "Mohamed", "m.zayani@iit.tn", "74 220 100", "Architectures Logicielles", "Génie Informatique"));
        Enseignant ens2 = enseignantRepository.save(new Enseignant(
                "Ben Salah", "Amira", "a.bensalah@iit.tn", "74 220 105", "Intelligence Artificielle", "Génie Informatique"));

        Entreprise ent1 = entrepriseRepository.save(new Entreprise(
                "Sofrecom Tunisie", "Télécoms & IT", "Technopôle El Ghazala, Tunis", "rh@sofrecom.tn", "71 850 000", "Karim Trabelsi"));
        Entreprise ent2 = entrepriseRepository.save(new Entreprise(
                "Vermeg", "FinTech", "Lac 2, Tunis", "stages@vermeg.com", "71 190 200", "Sonia Gharbi"));
        Entreprise ent3 = entrepriseRepository.save(new Entreprise(
                "Primatec Engineering", "Systèmes Embarqués", "Sfax Technopole", "contact@primatec.tn", "74 880 300", "Houssem Kammoun"));

        Etudiant et1 = new Etudiant("Derbel", "Chayma", "chayma.derbel@iit.tn", "22 111 222", "Génie Logiciel", "3ème année");
        et1.setEncadrant(ens1);
        etudiantRepository.save(et1);

        Etudiant et2 = new Etudiant("Khelifi", "Yassine", "yassine.khelifi@iit.tn", "23 444 555", "Génie Logiciel", "3ème année");
        et2.setEncadrant(ens1);
        etudiantRepository.save(et2);

        Etudiant et3 = new Etudiant("Mansouri", "Sarra", "sarra.mansouri@iit.tn", "24 777 888", "Data Science", "3ème année");
        et3.setEncadrant(ens2);
        etudiantRepository.save(et3);

        Stage s1 = new Stage();
        s1.setTitre("Plateforme microservices de suivi des stages");
        s1.setDescription("Conception et développement d'une architecture Spring Boot modulaire avec interfaces SSR et CSR.");
        s1.setDateDebut(LocalDate.of(2026, 2, 1));
        s1.setDateFin(LocalDate.of(2026, 6, 15));
        s1.setStatut(StatutStage.EN_COURS);
        s1.setPourcentageAvancement(65);
        s1.setNoteAvancement("Modules Entités, Services et contrôleurs MVC finalisés.");
        s1.setLivrableTitre("Dépôt GitHub & Maquette Thymeleaf");
        s1.setLivrableUrl("https://github.com/exemple/gestion-stages");
        s1.setEtudiant(et1);
        s1.setEntreprise(ent1);
        s1.setEnseignant(ens1);
        stageRepository.save(s1);

        EtapeProgression ep1 = new EtapeProgression("Cahier des charges", "Analyse fonctionnelle et UML", 1, s1);
        ep1.setValidee(true);
        ep1.setDateValidation(LocalDate.of(2026, 2, 20));
        etapeRepository.save(ep1);

        EtapeProgression ep2 = new EtapeProgression("Architecture & Persistance", "Modèle JPA et couche Service", 2, s1);
        ep2.setValidee(true);
        ep2.setDateValidation(LocalDate.of(2026, 3, 15));
        etapeRepository.save(ep2);

        etapeRepository.save(new EtapeProgression("Interfaces SSR & API REST", "Contrôleurs MVC, Thymeleaf et endpoints REST", 3, s1));
        etapeRepository.save(new EtapeProgression("Docker & Soutenance", "Conteneurisation et rapport final", 4, s1));

        ReunionSuivi r1 = new ReunionSuivi();
        r1.setDateReunion(LocalDateTime.of(2026, 3, 10, 14, 0));
        r1.setOrdreDuJour("Revue du diagramme de classes et des relations JPA");
        r1.setCompteRendu("Modèle validé. Passer à l'implémentation des contrôleurs MVC.");
        r1.setStatut("REALISEE");
        r1.setStage(s1);
        reunionRepository.save(r1);

        Observation obs1 = new Observation();
        obs1.setContenu("Très bonne structuration en couches et respect des conventions Spring.");
        obs1.setRecommandations("Ajouter la validation côté serveur sur les formulaires Thymeleaf.");
        obs1.setAuteurNom("Mohamed Zayani");
        obs1.setStage(s1);
        observationRepository.save(obs1);

        Stage s2 = new Stage();
        s2.setTitre("Portail client FinTech avec Angular & Spring");
        s2.setDescription("Développement d'un tableau de bord financier sécurisé.");
        s2.setDateDebut(LocalDate.of(2026, 2, 10));
        s2.setDateFin(LocalDate.of(2026, 6, 20));
        s2.setStatut(StatutStage.VALIDE);
        s2.setPourcentageAvancement(90);
        s2.setEtudiant(et2);
        s2.setEntreprise(ent2);
        s2.setEnseignant(ens1);
        stageRepository.save(s2);

        Stage s3 = new Stage();
        s3.setTitre("Pipeline MLOps pour la détection d'anomalies");
        s3.setDescription("Automatisation de l'entraînement et du déploiement de modèles.");
        s3.setDateDebut(LocalDate.of(2026, 3, 1));
        s3.setDateFin(LocalDate.of(2026, 7, 1));
        s3.setStatut(StatutStage.EN_ATTENTE);
        s3.setPourcentageAvancement(20);
        s3.setEtudiant(et3);
        s3.setEntreprise(ent3);
        s3.setEnseignant(ens2);
        stageRepository.save(s3);
    }
}
