package com.habitbet.api.service;

import com.habitbet.api.dto.response.ApiResponse;
import com.habitbet.api.entity.Habit;
import com.habitbet.api.entity.HabitLog;
import com.habitbet.api.entity.User;
import com.habitbet.api.entity.enums.HabitLogStatus;
import com.habitbet.api.exception.InvalidRequestException;
import com.habitbet.api.exception.ResourceNotFoundException;
import com.habitbet.api.exception.UnauthorizedException;
import com.habitbet.api.repository.HabitLogRepository;
import com.habitbet.api.repository.HabitRepository;
import com.habitbet.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class HabitLogService {

    private final HabitLogRepository habitLogRepository;
    private final HabitRepository habitRepository;
    private final UserRepository userRepository;
    private final CloudinaryService cloudinaryService;

    @Transactional
    public ApiResponse<String> checkIn(Long userId, Long habitId, MultipartFile file) {
        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(() -> new ResourceNotFoundException("Habit không tồn tại"));

        if (!habit.getUser().getId().equals(userId)) {
            throw new UnauthorizedException("Bạn không có quyền check-in Habit này");
        }

        if (habitLogRepository.existsByHabitIdAndLogDate(habitId, LocalDate.now())) {
            throw new InvalidRequestException("Bạn đã check-in Habit này hôm nay rồi!");
        }

        String mediaUrl = cloudinaryService.uploadImage(file);

        habit.setCurrentStreak(habit.getCurrentStreak() + 1);
        int currentStreak = habit.getCurrentStreak();

        // Tính toán Game Economy
        int earnedGems = 0;
        if (!habit.isBetMode()) {
            earnedGems += 5; // Safe Mode
        } else {
            earnedGems += (habit.getWagerAmount() * 2); // Bet Mode
        }

        // Cột mốc (Milestone Bonus)
        if (currentStreak == 7) earnedGems += 50;
        else if (currentStreak == 21) earnedGems += 200;
        else if (currentStreak == 100) earnedGems += 1000;

        User user = habit.getUser();
        user.setGems(user.getGems() + earnedGems);

        HabitLog log = HabitLog.builder()
                .habit(habit)
                .user(user)
                .mediaUrl(mediaUrl)
                .status(HabitLogStatus.COMPLETED)
                .logDate(LocalDate.now())
                .build();

        habitLogRepository.save(log);
        userRepository.save(user);
        habitRepository.save(habit);

        return ApiResponse.success("Check-in thành công! Bạn nhận được " + earnedGems + " Gems. Chuỗi hiện tại: " + currentStreak + " ngày.", null);
    }
}
