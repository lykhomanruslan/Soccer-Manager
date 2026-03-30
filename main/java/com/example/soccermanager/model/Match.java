package com.example.soccermanager.model;

public class Match implements SoccerEntity {
    private final String homeTeam;
    private final String awayTeam;
    private final String score;
    private final String competition;
    private final String date;
    private final String stadium;

    public Match(String homeTeam, String awayTeam, String score, String competition, String date, String stadium) {
        this.homeTeam = requireText(homeTeam, "Home team");
        this.awayTeam = requireText(awayTeam, "Away team");
        this.score = requireText(score, "Score");
        this.competition = requireText(competition, "Competition");
        this.date = requireText(date, "Date");
        this.stadium = requireText(stadium, "Stadium");
        if (!score.matches("\\d+-\\d+")) {
            throw new IllegalArgumentException("Score must have the format X-Y.");
        }
        if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException("Date must have the format YYYY-MM-DD.");
        }
    }

    private String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    @Override
    public String getId() {
        return (homeTeam + "_" + awayTeam + "_" + date).toLowerCase().replace(" ", "_");
    }

    @Override
    public String getName() {
        return homeTeam + " vs " + awayTeam;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public String getScore() {
        return score;
    }

    public String getCompetition() {
        return competition;
    }

    public String getDate() {
        return date;
    }

    public String getStadium() {
        return stadium;
    }
}
