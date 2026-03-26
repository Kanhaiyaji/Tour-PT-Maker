package com.pointcal.controller;

import com.pointcal.dto.UserResponse;
import com.pointcal.service.UserService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LeaderboardController {
    private final UserService userService;

    public LeaderboardController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/leaderboard")
    public List<UserResponse> leaderboard() {
        return userService.getLeaderboard();
    }
}
