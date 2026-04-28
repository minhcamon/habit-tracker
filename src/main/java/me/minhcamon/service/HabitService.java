package me.minhcamon.service;

import me.minhcamon.entity.Habit;
import me.minhcamon.entity.HabitLog;
import me.minhcamon.repository.HabitLogRepository;
import me.minhcamon.repository.HabitRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HabitService {
    private final HabitRepository habitRepository;
    private final HabitLogRepository habitLogRepository;

    public HabitService(HabitRepository habitRepository, HabitLogRepository habitLogRepository) {
        this.habitRepository = habitRepository;
        this.habitLogRepository = habitLogRepository;
    }

    public List<Habit> getAllHabits() {
        return habitRepository.findAll();
    }

    public Habit createHabit(Habit habit) {
        return habitRepository.save(habit);
    }

    public HabitLog logHabit(Long habitId) {
        Habit habit = habitRepository.findById(habitId).orElseThrow(() -> new RuntimeException("Khong tim thay thoi quen"));

        HabitLog log = new HabitLog();
        log.setHabit(habit);
        log.setCompeleteDate(LocalDateTime.now());

        return habitLogRepository.save(log);
    }

}
