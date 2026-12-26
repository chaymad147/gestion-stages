package com.iit.gestionstages.repository;

import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.entity.StatutStage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface StageRepository extends JpaRepository<Stage, Long> {
    List<Stage> findByEnseignantId(Long enseignantId);
    List<Stage> findByEtudiantId(Long etudiantId);
    Optional<Stage> findFirstByEtudiantIdOrderByDateDebutDesc(Long etudiantId);
    long countByStatut(StatutStage statut);
}
