package com.drvvdev.habittracker.controller;
import com.drvvdev.habittracker.service.StatsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import com.drvvdev.habittracker.dto.DailyStatsResponse;
import com.drvvdev.habittracker.dto.WeeklyStatsResponse;

@RestController
@RequestMapping("/api/stats")
public class StatsController {
    private final StatsService statsService;
    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }
    @GetMapping("/{habitId}/total")
    public int getTotalCompletions(@PathVariable Long habitId ) {
        return statsService.getTotalCompletions(habitId);
    }
    @GetMapping("/{habitId}/current-streak")
    public int getCurrentStreak(@PathVariable Long habitId) {
        return statsService.getCurrentStreak(habitId);
    }
    @GetMapping ("/{habitId}/best-streak")
    public int getBestStreak(@PathVariable Long habitId) {
        return statsService.getBestStreak(habitId);
    }
    @GetMapping ("/{habitId}/completion-rate")
    public double getCompletionRate(@PathVariable Long habitId) {
        return statsService.getCompletionRate(habitId);
    }
    @GetMapping ("/daily")
    public DailyStatsResponse getDailyStats() {
        return statsService.getDailyStats();
    }
    @GetMapping ("/week")
    public WeeklyStatsResponse getWeeklyStats() {
        return statsService.getWeeklyStats();
    }
}
