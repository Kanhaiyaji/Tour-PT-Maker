package com.pointcal.controller;

import com.pointcal.dto.AddMatchRequest;
import com.pointcal.dto.MatchResponse;
import com.pointcal.service.MatchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MatchController {
    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    @PostMapping("/addMatch")
    @ResponseStatus(HttpStatus.CREATED)
    public MatchResponse addMatch(@Valid @RequestBody AddMatchRequest request) {
        return matchService.addMatch(request);
    }
}
