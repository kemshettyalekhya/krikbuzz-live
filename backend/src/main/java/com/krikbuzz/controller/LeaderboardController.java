
package com.krikbuzz.controller;

import com.krikbuzz.entity.Prediction;
import com.krikbuzz.entity.Match;
import com.krikbuzz.repository.PredictionRepository;
import com.krikbuzz.repository.MatchRepository;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/leaderboard")
@CrossOrigin(origins = "*")
public class LeaderboardController {

    private final PredictionRepository predictionRepository;
    private final MatchRepository matchRepository;

    public LeaderboardController(
            PredictionRepository predictionRepository,
            MatchRepository matchRepository) {
        this.predictionRepository = predictionRepository;
        this.matchRepository = matchRepository;
    }

    @GetMapping
    public List<Map<String, Object>> getLeaderboard() {

        Match match = matchRepository.findById(1L).orElse(null);

        if (match == null) {
            return new ArrayList<>();
        }

        List<Prediction> predictions = predictionRepository.findAll();

        List<Map<String, Object>> leaderboard = new ArrayList<>();

        for (Prediction prediction : predictions) {

            int runDifference = Math.abs(
                prediction.getPredictedRuns() - match.getRuns()
            );

            int wicketDifference = Math.abs(
                prediction.getPredictedWickets() - match.getWickets()
            );

            int points = Math.max(
                0, 100 - runDifference - (wicketDifference * 10)
            );

            Map<String, Object> entry = new HashMap<>();

            entry.put("username", prediction.getUsername());
            entry.put("predictedRuns", prediction.getPredictedRuns());
            entry.put("predictedWickets", prediction.getPredictedWickets());
            entry.put("points", points);

            leaderboard.add(entry);
        }

        leaderboard.sort((a, b) ->
            Integer.compare(
                (Integer) b.get("points"),
                (Integer) a.get("points")
            )
        );

        for (int i = 0; i < leaderboard.size(); i++) {
            leaderboard.get(i).put("rank", i + 1);
        }

        return leaderboard;
    }
}
