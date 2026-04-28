package me.minhcamon.controller;

import me.minhcamon.entity.Habit;
import me.minhcamon.entity.HabitLog;
import me.minhcamon.service.HabitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habits")
public class HabitController {
    private final HabitService habitService;

    public HabitController(HabitService habitService) {
        this.habitService = habitService;
    }

    @GetMapping
    public List<Habit> list() {
        return habitService.getAllHabits();
    }

    @PostMapping
    public Habit add(@RequestBody Habit habit) {
        return habitService.createHabit(habit);
    }

    @PostMapping("/{id}/log")
    public HabitLog log(@PathVariable Long id) {
        return habitService.logHabit(id);
    }

}
