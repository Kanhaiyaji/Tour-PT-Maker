package com.pointcal.dto;

public class MatchResponse {
    private Long matchId;
    private int pointsEarned;
    private int totalPoints;

    public MatchResponse(Long matchId, int pointsEarned, int totalPoints) {
        this.matchId = matchId;
        this.pointsEarned = pointsEarned;
        this.totalPoints = totalPoints;
    }

    public Long getMatchId() {
        return matchId;
    }

    public int getPointsEarned() {
        return pointsEarned;
    }

    public int getTotalPoints() {
        return totalPoints;
    }
}
