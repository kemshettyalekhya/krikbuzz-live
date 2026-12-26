
package com.krikbuzz.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "predictions")
public class Prediction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long matchId;
    private String username;
    private int predictedRuns;
    private int predictedWickets;

    public Prediction() {}

    public Long getId() {
        return id;
    }

    public Long getMatchId() {
        return matchId;
    }

    public void setMatchId(Long matchId) {
        this.matchId = matchId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getPredictedRuns() {
        return predictedRuns;
    }

    public void setPredictedRuns(int predictedRuns) {
        this.predictedRuns = predictedRuns;
    }

    public int getPredictedWickets() {
        return predictedWickets;
    }

    public void setPredictedWickets(int predictedWickets) {
        this.predictedWickets = predictedWickets;
    }
}
