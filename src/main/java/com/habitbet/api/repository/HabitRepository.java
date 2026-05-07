package com.habitbet.api.repository;

import com.habitbet.api.entity.Habit;
import com.habitbet.api.entity.enums.HabitStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HabitRepository extends JpaRepository<Habit, Long> {

    int countByUserIdAndStatus(Long userId, HabitStatus status);

    List<Habit> findAllByUserIdAndStatus(Long userId, HabitStatus status);

    @Query("SELECT h FROM Habit h WHERE h.status = 'ACTIVE' AND NOT EXISTS (" +
           "SELECT 1 FROM HabitLog hl WHERE hl.habit = h AND hl.logDate = CURRENT_DATE)")
    List<Habit> findActiveHabitsWithoutLogToday();
}
