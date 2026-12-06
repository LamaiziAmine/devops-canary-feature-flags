package com.canary.studentmanagement.service;

import io.getunleash.DefaultUnleash;
import io.getunleash.Unleash;
import io.getunleash.util.UnleashConfig;
import jakarta.annotation.PreDestroy;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class FeatureFlagService {

    private final Unleash unleash;

    public FeatureFlagService(
            @Value("${unleash.api-url}") String apiUrl,
            @Value("${unleash.api-token}") String apiToken,
            @Value("${unleash.app-name}") String appName) {
        UnleashConfig config = UnleashConfig.builder()
                .appName(appName)
                .instanceId(appName + "-" + UUID.randomUUID())
                .unleashAPI(apiUrl)
                .apiKey(apiToken)
                .build();
        this.unleash = new DefaultUnleash(config);
    }

    public boolean isAdvancedSearchEnabled() {
        return unleash.isEnabled("new_student_search");
    }

    @PreDestroy
    public void shutdown() {
        unleash.shutdown();
    }
}