package com.habitbet.api.repository;

import com.habitbet.api.entity.HabitLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface HabitLogRepository extends JpaRepository<HabitLog, Long> {

    boolean existsByHabitIdAndLogDate(Long habitId, LocalDate logDate);

    @Query("SELECT hl FROM HabitLog hl WHERE hl.user.id IN :friendIds ORDER BY hl.createdAt DESC")
    Page<HabitLog> findNewsFeedByFriendIds(@Param("friendIds") List<Long> friendIds, Pageable pageable);
}
