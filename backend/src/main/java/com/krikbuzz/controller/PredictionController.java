
package com.krikbuzz.controller;

import com.krikbuzz.entity.Prediction;
import com.krikbuzz.repository.PredictionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/predictions")
@CrossOrigin(origins = "*")
public class PredictionController {

    private final PredictionRepository predictionRepository;

    public PredictionController(PredictionRepository predictionRepository) {
        this.predictionRepository = predictionRepository;
    }

    @GetMapping("/match/{matchId}")
    public List<Prediction> getPredictions(@PathVariable Long matchId) {
        return predictionRepository.findByMatchId(matchId);
    }

    @PostMapping
    public Prediction addPrediction(@RequestBody Prediction prediction) {
        return predictionRepository.save(prediction);
    }
}
