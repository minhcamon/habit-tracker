package me.minhcamon.controller;

import me.minhcamon.entity.Habit;
import me.minhcamon.service.HabitService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/habits") // Tất cả các đường dẫn bắt đầu bằng /habits
public class HabitViewController {

    private final HabitService habitService;

    public HabitViewController(HabitService habitService) {
        this.habitService = habitService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("habits", habitService.getAllHabits());
        return "index";
    }

    @PostMapping("/add")
    public String addHabit(@ModelAttribute Habit habit) {
        habitService.createHabit(habit);
        return "redirect:/habits"; // Lưu xong quay lại trang chủ
    }

    @PostMapping("/{id}/log")
    public String logHabit(@PathVariable Long id) {
        habitService.logHabit(id);
        return "redirect:/habits"; // Check-in xong quay lại trang chủ
    }
}