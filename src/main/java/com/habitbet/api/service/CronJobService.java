package com.habitbet.api.service;

import com.habitbet.api.entity.Habit;
import com.habitbet.api.entity.HabitLog;
import com.habitbet.api.entity.User;
import com.habitbet.api.entity.enums.HabitLogStatus;
import com.habitbet.api.repository.HabitLogRepository;
import com.habitbet.api.repository.HabitRepository;
import com.habitbet.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CronJobService {

    private final HabitRepository habitRepository;
    private final HabitLogRepository habitLogRepository;
    private final UserRepository userRepository;

    @Scheduled(cron = "59 59 23 * * ?")
    @Transactional
    public void executeThePunisher() {
        log.info("Bắt đầu chạy CronJob: The Punisher - Quét phạt cuối ngày");
        List<Habit> missedHabits = habitRepository.findActiveHabitsWithoutLogToday();
        LocalDate today = LocalDate.now();

        for (Habit habit : missedHabits) {
            habit.setCurrentStreak(0); // Cắt chuỗi vì bỏ lỡ

            if (habit.isBetMode()) {
                User user = habit.getUser();
                int currentGems = user.getGems();
                int wager = habit.getWagerAmount();
                
                if (currentGems >= wager) {
                    user.setGems(currentGems - wager);
                } else {
                    user.setGems(0); // Không cho âm tiền
                    habit.setBetMode(false); // Buộc tắt Bet Mode
                }
                userRepository.save(user);
            }

            HabitLog missedLog = HabitLog.builder()
                    .habit(habit)
                    .user(habit.getUser())
                    .status(HabitLogStatus.MISSED)
                    .logDate(today)
                    .build();
            
            habitLogRepository.save(missedLog);
        }
        
        habitRepository.saveAll(missedHabits);
        log.info("Hoàn thành The Punisher. Đã xử lý {} Habit lỡ hẹn.", missedHabits.size());
    }

    @Scheduled(cron = "1 0 0 * * ?")
    @Transactional
    public void executeUniversalBasicIncome() {
        log.info("Bắt đầu chạy CronJob: UBI - Cấp phát 10 Free Gems đầu ngày");
        userRepository.addGemsToAllUsers(10);
        log.info("Hoàn thành UBI.");
    }
}
