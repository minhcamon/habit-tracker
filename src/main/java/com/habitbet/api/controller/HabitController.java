package com.habitbet.api.controller;

import com.habitbet.api.dto.request.HabitCreateRequest;
import com.habitbet.api.dto.response.ApiResponse;
import com.habitbet.api.dto.response.HabitResponse;
import com.habitbet.api.security.SecurityUtils;
import com.habitbet.api.service.HabitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habits")
@RequiredArgsConstructor
public class HabitController {

    private final HabitService habitService;

    @PostMapping
    public ResponseEntity<ApiResponse<HabitResponse>> createHabit(@Valid @RequestBody HabitCreateRequest request) {
        Long userId = SecurityUtils.getCurrentUserId();
        HabitResponse response = habitService.createHabit(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Tạo Habit thành công", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<HabitResponse>>> getActiveHabits() {
        Long userId = SecurityUtils.getCurrentUserId();
        List<HabitResponse> response = habitService.getActiveHabits(userId);
        return ResponseEntity.ok(ApiResponse.success("Lấy danh sách Habit thành công", response));
    }
}
