package com.pointcal.controller;

import com.pointcal.dto.SettingsResponse;
import com.pointcal.dto.SettingsUpdateRequest;
import com.pointcal.service.SettingsService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SettingsController {
    private final SettingsService settingsService;

    public SettingsController(SettingsService settingsService) {
        this.settingsService = settingsService;
    }

    @GetMapping("/settings")
    public SettingsResponse getSettings() {
        return settingsService.getCurrentSettings();
    }

    @PutMapping("/settings")
    public SettingsResponse updateSettings(@Valid @RequestBody SettingsUpdateRequest request) {
        return settingsService.updateSettings(request);
    }
}
