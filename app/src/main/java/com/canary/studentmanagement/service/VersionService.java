package com.canary.studentmanagement.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class VersionService {

    @Value("${app.version:v1}")
    private String version;

    public String getVersion() {
        return version;
    }

    public boolean isV2() {
        return "v2".equalsIgnoreCase(version);
    }
}