package com.habitbet.api.controller;

import com.habitbet.api.dto.response.ApiResponse;
import com.habitbet.api.exception.InvalidRequestException;
import com.habitbet.api.security.SecurityUtils;
import com.habitbet.api.service.HabitLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/habits")
@RequiredArgsConstructor
public class HabitLogController {

    private final HabitLogService habitLogService;

    @PostMapping(value = "/{habitId}/check-in", consumes = "multipart/form-data")
    public ResponseEntity<ApiResponse<String>> checkIn(
            @PathVariable Long habitId,
            @RequestParam("file") MultipartFile file) {
        
        if (file == null || file.isEmpty()) {
            throw new InvalidRequestException("File ảnh check-in không được để trống");
        }

        Long userId = SecurityUtils.getCurrentUserId();
        ApiResponse<String> response = habitLogService.checkIn(userId, habitId, file);
        
        return ResponseEntity.ok(response);
    }
}
