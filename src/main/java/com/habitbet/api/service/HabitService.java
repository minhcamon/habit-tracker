package com.habitbet.api.service;

import com.habitbet.api.dto.request.HabitCreateRequest;
import com.habitbet.api.dto.response.HabitResponse;
import com.habitbet.api.entity.Habit;
import com.habitbet.api.entity.User;
import com.habitbet.api.entity.enums.HabitStatus;
import com.habitbet.api.exception.InvalidRequestException;
import com.habitbet.api.exception.LimitExceededException;
import com.habitbet.api.exception.ResourceNotFoundException;
import com.habitbet.api.repository.HabitRepository;
import com.habitbet.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HabitService {

    private final HabitRepository habitRepository;
    private final UserRepository userRepository;

    public HabitResponse createHabit(Long userId, HabitCreateRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));

        // Validate Freemium
        int activeHabitCount = habitRepository.countByUserIdAndStatus(userId, HabitStatus.ACTIVE);
        if (activeHabitCount >= 3) {
            throw new LimitExceededException("Bạn chỉ được phép có tối đa 3 Habit đang ACTIVE. Hãy nâng cấp hoặc hoàn thành Habit cũ.");
        }

        // Validate Bet Mode
        if (request.isBetMode()) {
            if (request.wagerAmount() == null || request.wagerAmount() <= 0) {
                throw new InvalidRequestException("Tiền cược phải lớn hơn 0");
            }
            if (user.getGems() < request.wagerAmount()) {
                throw new InvalidRequestException("Không đủ Gem để cược");
            }
        }

        Habit habit = Habit.builder()
                .user(user)
                .name(request.title())
                .whyLayer(request.whyLayer())
                .targetMetric(request.targetMetric())
                .betMode(request.isBetMode())
                .wagerAmount(request.isBetMode() ? request.wagerAmount() : 0)
                .currentStreak(0)
                .status(HabitStatus.ACTIVE)
                .build();

        habit = habitRepository.save(habit);

        return mapToResponse(habit);
    }

    public List<HabitResponse> getActiveHabits(Long userId) {
        List<Habit> habits = habitRepository.findAllByUserIdAndStatus(userId, HabitStatus.ACTIVE);
        return habits.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    private HabitResponse mapToResponse(Habit habit) {
        return new HabitResponse(
                habit.getId(),
                habit.getName(),
                habit.getWhyLayer(),
                habit.getTargetMetric(),
                habit.isBetMode(),
                habit.getWagerAmount(),
                habit.getCurrentStreak(),
                habit.getStatus(),
                habit.getCreatedAt()
        );
    }
}
