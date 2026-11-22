package com.drvvdev.habittracker.service;

import com.drvvdev.habittracker.repository.HabitRepository;
import com.drvvdev.habittracker.repository.RecordRepository;
import org.springframework.stereotype.Service;
import com.drvvdev.habittracker.entity.Record;
import java.util.Comparator;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;
import com.drvvdev.habittracker.entity.Habit;
import java.time.temporal.ChronoUnit;


@Service
public class StatsService {
    private final HabitRepository habitRepository;
    private final RecordRepository recordRepository;

    public StatsService(HabitRepository habitRepository, RecordRepository recordRepository) {
        this.habitRepository = habitRepository;
        this.recordRepository = recordRepository;
    }

    public int getTotalCompletions(Long habitId) {
        List<Record> records = recordRepository.findAll();
        int count = 0;
        for (Record record : records) {
            if (record.getHabitId().equals(habitId)) {
                count++;
            }
        }
        return count;
    }

    public int getCurrentStreak(Long habitId) {
        List<Record> records = recordRepository.findAll();
        int count = 0;
        LocalDate expectedDate = LocalDate.now();
        HashSet<LocalDate> dates = new HashSet<>();
        for (Record record : records) {
            if (record.getHabitId().equals(habitId)) {
                dates.add(record.getDate());
            }
        }
        while (dates.contains(expectedDate)) {
            count++;
            expectedDate = expectedDate.minusDays(1);
        }
        return count;
    }
    public int getBestStreak(Long habitId) {
        int currentStreak = 0;
        int bestStreak = 0;
        List<Record> records = recordRepository.findAll();

        HashSet<LocalDate> dates = new HashSet<>();
        for (Record record : records) {
            if (record.getHabitId().equals(habitId)) {
                dates.add(record.getDate());
            }
        }
        TreeSet<LocalDate> sortedDates = new TreeSet<>(dates);
        LocalDate previousDate = null;
        for (LocalDate date : sortedDates) {
            if (previousDate == null) {
                currentStreak = 1;
            }
            else if (previousDate.plusDays(1).equals(date)) {
                currentStreak++;
            } else {
                currentStreak = 1;
            }
            if (currentStreak > bestStreak) {
                bestStreak = currentStreak;
                previousDate = date;
            }
        }
        return bestStreak;
    }
    public double getCompletionRate(Long habitId) {
        Habit habit = habitRepository.findById(habitId).orElseThrow();
        LocalDate startDate = habit.getCreatedAt().toLocalDate();
       long totalDays = ChronoUnit.DAYS.between(startDate, LocalDate.now())+1;
        List<Record> records = recordRepository.findAll();
        HashSet<LocalDate> completedDates  = new HashSet<>();
        for (Record record : records) {
            if (record.getHabitId().equals(habitId)
                    && !record.getDate().isBefore(startDate)
                    && !record.getDate().isAfter(LocalDate.now())) {
                completedDates.add(record.getDate());
            }
        }
        return completedDates.size() * 100.0 / totalDays;
    }
}





