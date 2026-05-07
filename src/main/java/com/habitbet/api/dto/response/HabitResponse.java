package com.habitbet.api.dto.response;

import com.habitbet.api.entity.enums.HabitStatus;

import java.time.LocalDateTime;

public record HabitResponse(
        Long id,
        String title,
        String whyLayer,
        String targetMetric,
        boolean isBetMode,
        Integer wagerAmount,
        Integer currentStreak,
        HabitStatus status,
        LocalDateTime createdAt
) {}
