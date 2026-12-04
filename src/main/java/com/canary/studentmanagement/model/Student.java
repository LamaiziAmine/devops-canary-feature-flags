package com.canary.studentmanagement.model;

public record Student(
        Long id,
        String name,
        String email,
        String city
) {}