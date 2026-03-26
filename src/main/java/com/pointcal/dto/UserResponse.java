package com.pointcal.dto;

public class UserResponse {
    private Long id;
    private String name;
    private int totalPoints;

    public UserResponse(Long id, String name, int totalPoints) {
        this.id = id;
        this.name = name;
        this.totalPoints = totalPoints;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTotalPoints() {
        return totalPoints;
    }
}
