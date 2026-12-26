
package com.krikbuzz.controller;

import com.krikbuzz.entity.Match;
import com.krikbuzz.entity.Ball;
import com.krikbuzz.repository.MatchRepository;
import com.krikbuzz.repository.BallRepository;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/matches")
@CrossOrigin(origins = "*")
public class MatchController {

    private final MatchRepository matchRepository;
    private final BallRepository ballRepository;

    public MatchController(
            MatchRepository matchRepository,
            BallRepository ballRepository) {
        this.matchRepository = matchRepository;
        this.ballRepository = ballRepository;
    }

    @GetMapping
    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    @PostMapping
    public Match createMatch(@RequestBody Match match) {
        return matchRepository.save(match);
    }

    @GetMapping("/{id}")
    public Match getMatchById(@PathVariable Long id) {
        return matchRepository.findById(id).orElse(null);
    }

    @GetMapping("/{id}/score")
    public Match getLiveScore(@PathVariable Long id) {

        Match match = matchRepository.findById(id).orElse(null);

        if (match == null) {
            return null;
        }

        List<Ball> balls = ballRepository.findByMatchId(id);

        int totalRuns = 0;
        int totalWickets = 0;
        int legalBalls = 0;

        for (Ball ball : balls) {
            totalRuns += ball.getRuns();
            totalWickets += ball.getWickets();

            // Count each recorded delivery as one legal ball
            legalBalls++;
        }

        int completedOvers = legalBalls / 6;
        int remainingBalls = legalBalls % 6;

        match.setRuns(totalRuns);
        match.setWickets(totalWickets);
        match.setOvers(completedOvers + (remainingBalls / 10.0));

        return matchRepository.save(match);
    }
}


