package com.canary.studentmanagement.service;

import org.springframework.stereotype.Service;

@Service
public class FeatureFlagService {

    public boolean isAdvancedSearchEnabled() {

        return Boolean.parseBoolean(
            System.getenv().getOrDefault(
                "FEATURE_ADVANCED_SEARCH",
                "false"
            )
        );
    }
}