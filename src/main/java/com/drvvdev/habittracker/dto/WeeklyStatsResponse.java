package com.drvvdev.habittracker.dto;
import java.util.List;

public class WeeklyStatsResponse {
    private List<WeeklyDayResponse> week;

    public List<WeeklyDayResponse> getWeek() {
        return week;
    }

    public void setWeek(List<WeeklyDayResponse> week) {
        this.week = week;
    }
}
