package com.drvvdev.habittracker.dto;

import java.time.LocalDate;
import java.util.List;

public class DailyStatsResponse {
    private LocalDate date;

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public List<DailyHabitResponse> getHabits() {
        return habits;
    }

    public void setHabits(List<DailyHabitResponse> habits) {
        this.habits = habits;
    }

    private List<DailyHabitResponse> habits;
}
