package com.pointcal.repository;

import com.pointcal.entity.Settings;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SettingsRepository extends JpaRepository<Settings, Long> {
    Optional<Settings> findTopByOrderByIdDesc();
}
