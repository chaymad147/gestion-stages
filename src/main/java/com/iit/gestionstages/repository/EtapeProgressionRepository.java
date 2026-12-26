package com.iit.gestionstages.repository;

import com.iit.gestionstages.entity.EtapeProgression;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EtapeProgressionRepository extends JpaRepository<EtapeProgression, Long> {
    List<EtapeProgression> findByStageIdOrderByOrdreAsc(Long stageId);
}
