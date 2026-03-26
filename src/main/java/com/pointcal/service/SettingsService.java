package com.pointcal.service;

import com.pointcal.dto.SettingsResponse;
import com.pointcal.dto.SettingsUpdateRequest;
import com.pointcal.entity.Settings;
import com.pointcal.repository.SettingsRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SettingsService {
    private final SettingsRepository settingsRepository;

    public SettingsService(SettingsRepository settingsRepository) {
        this.settingsRepository = settingsRepository;
    }

    @Transactional(readOnly = true)
    public Settings getCurrentSettingsEntity() {
        return settingsRepository.findTopByOrderByIdDesc().orElseGet(this::createDefaultSettings);
    }

    @Transactional(readOnly = true)
    public SettingsResponse getCurrentSettings() {
        Settings settings = getCurrentSettingsEntity();
        return toResponse(settings);
    }

    @Transactional
    public SettingsResponse updateSettings(SettingsUpdateRequest request) {
        Settings settings = getCurrentSettingsEntity();
        settings.setPerKillPoint(request.getPerKillPoint());
        settings.setPos1(request.getPos1());
        settings.setPos2(request.getPos2());
        settings.setPos3(request.getPos3());
        settings.setPos4(request.getPos4());
        settings.setPos5(request.getPos5());
        settings.setPos6(request.getPos6());
        settings.setPos7(request.getPos7());

        Settings saved = settingsRepository.save(settings);
        return toResponse(saved);
    }

    private SettingsResponse toResponse(Settings settings) {
        return new SettingsResponse(
                settings.getPerKillPoint(),
                settings.getPos1(),
                settings.getPos2(),
                settings.getPos3(),
                settings.getPos4(),
                settings.getPos5(),
                settings.getPos6(),
                settings.getPos7()
        );
    }

    private Settings createDefaultSettings() {
        Settings settings = new Settings();
        settings.setPerKillPoint(1);
        settings.setPos1(10);
        settings.setPos2(6);
        settings.setPos3(5);
        settings.setPos4(4);
        settings.setPos5(3);
        settings.setPos6(2);
        settings.setPos7(1);
        return settingsRepository.save(settings);
    }
}
