package com.iit.gestionstages.repository;

import com.iit.gestionstages.entity.ReunionSuivi;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReunionSuiviRepository extends JpaRepository<ReunionSuivi, Long> {
    List<ReunionSuivi> findByStageIdOrderByDateReunionDesc(Long stageId);
}
