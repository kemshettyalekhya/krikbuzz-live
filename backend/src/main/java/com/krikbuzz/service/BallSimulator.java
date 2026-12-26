
package com.krikbuzz.service;

import com.krikbuzz.entity.Ball;
import com.krikbuzz.repository.BallRepository;

import jakarta.annotation.PostConstruct;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BallSimulator {

    private final BallRepository ballRepository;
    private final CricketWebSocketHandler webSocketHandler;

    private int ballNumber = 1;
    private int overNumber = 0;

    public BallSimulator(
            BallRepository ballRepository,
            CricketWebSocketHandler webSocketHandler) {
        this.ballRepository = ballRepository;
        this.webSocketHandler = webSocketHandler;
    }

    @PostConstruct
    public void initializeCounters() {

        List<Ball> balls = ballRepository.findByMatchId(1L);

        if (balls == null || balls.isEmpty()) {
            ballNumber = 1;
            overNumber = 0;
            return;
        }

        int totalBalls = balls.size();

        overNumber = totalBalls / 6;
        ballNumber = (totalBalls % 6) + 1;
    }

    @Scheduled(fixedRate = 3000)
    public void generateBall() {

        try {
            Ball ball = new Ball();

            ball.setMatchId(1L);
            ball.setInnings(1);
            ball.setOverNumber(overNumber);
            ball.setBallNumber(ballNumber);
            ball.setBatsman("Virat Kohli");
            ball.setBowler("Pat Cummins");
            ball.setRuns((int) (Math.random() * 7));
            ball.setWickets(0);
            ball.setExtras("NONE");

            Ball savedBall = ballRepository.saveAndFlush(ball);

            System.out.println(
                "BALL SAVED: ID = " + savedBall.getId()
                + ", Over = " + savedBall.getOverNumber()
                + ", Ball = " + savedBall.getBallNumber()
                + ", Runs = " + savedBall.getRuns()
            );

            String message = String.format(
                "{\"type\":\"BALL_UPDATE\",\"runs\":%d,\"wickets\":%d,\"over\":%d,\"ball\":%d}",
                savedBall.getRuns(),
                savedBall.getWickets(),
                savedBall.getOverNumber(),
                savedBall.getBallNumber()
            );

            webSocketHandler.broadcast(message);

            ballNumber++;

            if (ballNumber > 6) {
                ballNumber = 1;
                overNumber++;
            }

        } catch (Exception e) {
            System.err.println("BALL SAVE FAILED:");
            e.printStackTrace();
        }
    }
}
