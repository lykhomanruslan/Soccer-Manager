package com.example.soccermanager.model;

public class Player implements SoccerEntity {
    private final String name;
    private final int age;
    private final String nationality;
    private final String position;
    private final String team;
    private final int jerseyNumber;

    public Player(String name, int age, String nationality, String position, String team, int jerseyNumber) {
        this.name = requireText(name, "Player name");
        this.nationality = requireText(nationality, "Nationality");
        this.position = requireText(position, "Position");
        this.team = requireText(team, "Team");
        if (age <= 0 || age > 60) {
            throw new IllegalArgumentException("Age must be between 1 and 60.");
        }
        if (jerseyNumber <= 0 || jerseyNumber > 99) {
            throw new IllegalArgumentException("Jersey number must be between 1 and 99.");
        }
        this.age = age;
        this.jerseyNumber = jerseyNumber;
    }

    private String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    @Override
    public String getId() {
        return (name + "_" + team).toLowerCase().replace(" ", "_");
    }

    @Override
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getNationality() {
        return nationality;
    }

    public String getPosition() {
        return position;
    }

    public String getTeam() {
        return team;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }
}
