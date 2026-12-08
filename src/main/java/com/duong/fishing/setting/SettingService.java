package com.duong.fishing.setting;

import java.util.Optional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class SettingService {

    private final SettingRepository settingRepository;

    public Optional<String> getValueFromKey(String key) {
        return settingRepository
            .findById(key)
            .map(Setting::getValue)
            .map(String::trim)
            .filter(value -> !value.isEmpty());
    }
}
