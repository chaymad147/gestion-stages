package com.iit.gestionstages.repository;

import com.iit.gestionstages.entity.Observation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ObservationRepository extends JpaRepository<Observation, Long> {
    List<Observation> findByStageIdOrderByDateCreationDesc(Long stageId);
}
