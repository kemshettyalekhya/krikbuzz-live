
package com.krikbuzz.controller;

import com.krikbuzz.entity.Ball;
import com.krikbuzz.repository.BallRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/balls")
@CrossOrigin(origins = "*")
public class BallController {

    private final BallRepository ballRepository;

    public BallController(BallRepository ballRepository) {
        this.ballRepository = ballRepository;
    }

    @GetMapping
    public List<Ball> getAllBalls() {
        return ballRepository.findAll();
    }

    @PostMapping
    public Ball addBall(@RequestBody Ball ball) {
        return ballRepository.save(ball);
    }

    @GetMapping("/match/{matchId}")
    public List<Ball> getBallsByMatchId(@PathVariable Long matchId) {
        return ballRepository.findByMatchId(matchId);
    }
}

