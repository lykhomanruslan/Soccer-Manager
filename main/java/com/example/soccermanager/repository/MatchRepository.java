package com.example.soccermanager.repository;

import com.example.soccermanager.model.Match;

import java.util.List;

public class MatchRepository extends Repository<Match> {
    public List<Match> filterByTeam(String team) {
        if (team == null || team.trim().isEmpty()) {
            return getAll();
        }
        String safeTeam = team.trim().toLowerCase();
        return filter(match -> match.getHomeTeam().toLowerCase().contains(safeTeam)
                || match.getAwayTeam().toLowerCase().contains(safeTeam));
    }
}
