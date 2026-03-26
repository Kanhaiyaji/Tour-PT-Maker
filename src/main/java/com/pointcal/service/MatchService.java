package com.pointcal.service;

import com.pointcal.dto.AddMatchRequest;
import com.pointcal.dto.MatchResponse;
import com.pointcal.entity.Match;
import com.pointcal.entity.Settings;
import com.pointcal.entity.User;
import com.pointcal.repository.MatchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MatchService {
    private final MatchRepository matchRepository;
    private final UserService userService;
    private final SettingsService settingsService;

    public MatchService(MatchRepository matchRepository, UserService userService, SettingsService settingsService) {
        this.matchRepository = matchRepository;
        this.userService = userService;
        this.settingsService = settingsService;
    }

    @Transactional
    public MatchResponse addMatch(AddMatchRequest request) {
        User user = userService.getUserEntity(request.getUserId());
        Settings settings = settingsService.getCurrentSettingsEntity();

        int positionPoints = getPositionPoints(settings, request.getPosition());
        int pointsEarned = (request.getKills() * settings.getPerKillPoint()) + positionPoints;

        Match match = new Match();
        match.setUser(user);
        match.setKills(request.getKills());
        match.setPosition(request.getPosition());
        match.setPointsEarned(pointsEarned);

        Match saved = matchRepository.save(match);
        user.setTotalPoints(user.getTotalPoints() + pointsEarned);

        return new MatchResponse(saved.getId(), pointsEarned, user.getTotalPoints());
    }

    private int getPositionPoints(Settings settings, int position) {
        return switch (position) {
            case 1 -> settings.getPos1();
            case 2 -> settings.getPos2();
            case 3 -> settings.getPos3();
            case 4 -> settings.getPos4();
            case 5 -> settings.getPos5();
            case 6 -> settings.getPos6();
            case 7 -> settings.getPos7();
            default -> throw new IllegalArgumentException("Position must be between 1 and 7");
        };
    }
}
