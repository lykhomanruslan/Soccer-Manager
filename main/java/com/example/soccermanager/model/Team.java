package com.example.soccermanager.model;

public class Team implements SoccerEntity {
    private final String name;
    private final String country;
    private final String league;
    private final String stadium;
    private final int foundedYear;

    public Team(String name, String country, String league, String stadium, int foundedYear) {
        this.name = requireText(name, "Team name");
        this.country = requireText(country, "Country");
        this.league = requireText(league, "League");
        this.stadium = requireText(stadium, "Stadium");
        if (foundedYear < 1800 || foundedYear > 2100) {
            throw new IllegalArgumentException("Founded year is invalid: " + foundedYear);
        }
        this.foundedYear = foundedYear;
    }

    private String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    @Override
    public String getId() {
        return name.toLowerCase().replace(" ", "_");
    }

    @Override
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getLeague() {
        return league;
    }

    public String getStadium() {
        return stadium;
    }

    public int getFoundedYear() {
        return foundedYear;
    }
}
