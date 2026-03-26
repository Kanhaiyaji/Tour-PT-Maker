package com.pointcal.dto;

import jakarta.validation.constraints.NotBlank;

public class UserCreateRequest {
    @NotBlank
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
