
package com.krikbuzz.controller;

import com.krikbuzz.entity.Match;
import com.krikbuzz.repository.MatchRepository;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/ask")
@CrossOrigin(origins = "*")
public class AskController {

    private final MatchRepository matchRepository;

    public AskController(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;
    }

    @PostMapping
    public Map<String, String> askQuestion(
            @RequestBody Map<String, String> request) {

        String question = request.get("question");

        if (question == null || question.isBlank()) {
            return Map.of("answer", "Please enter a cricket question.");
        }

        String q = question.toLowerCase();

        Match match = matchRepository.findById(1L).orElse(null);

        if (match == null) {
            return Map.of("answer", "No match information is available.");
        }

        String answer;

        if (q.contains("score") || q.contains("runs")) {
            answer = "Current score: " + match.getTeam1()
                    + " " + match.getRuns() + "/" + match.getWickets()
                    + " against " + match.getTeam2()
                    + ". Overs: " + match.getOvers();

        } else if (q.contains("wicket")) {
            answer = "Current wickets: " + match.getWickets()
                    + " wickets have fallen.";

        } else if (q.contains("overs") || q.contains("over")) {
            answer = "Current overs: " + match.getOvers();

        } else if (q.contains("team") || q.contains("playing")
                || q.contains("match")) {
            answer = "The current match is " + match.getTeam1()
                    + " vs " + match.getTeam2() + ".";

        } else if (q.contains("prediction")) {
            answer = "Visit the Predictions tab to submit your match prediction.";

        } else if (q.contains("winner") || q.contains("win")) {
            answer = "The match is currently in progress. Check the live score and predictions for updates.";

        } else if (q.contains("hello") || q.contains("hi")) {
            answer = "Hello! Welcome to Krikbuzz Live. Ask me about the current cricket match.";

        } else if (q.contains("help")) {
            answer = "You can ask me about the current score, runs, wickets, overs, teams, predictions or possible winner.";

        } else {
            answer = "Sorry, I can only answer questions about the current match, score, runs, wickets, overs, teams and predictions.";
        }

        return Map.of("answer", answer);
    }
}
