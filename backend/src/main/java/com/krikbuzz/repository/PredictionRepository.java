
package com.krikbuzz.repository;

import com.krikbuzz.entity.Prediction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PredictionRepository
        extends JpaRepository<Prediction, Long> {

    List<Prediction> findByMatchId(Long matchId);
}
