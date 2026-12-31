package com.example.Daily_Task_Management.dto;

import com.example.Daily_Task_Management.enums.Priority;

import java.time.LocalDateTime;

public record TaskResponseDto(
        Long id,
        String title,
        String description,
        Priority priority,
        boolean completed,
        LocalDateTime createdAt
) {}

