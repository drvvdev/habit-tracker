package com.drvvdev.habittracker.service;
import com.drvvdev.habittracker.entity.User;
import com.drvvdev.habittracker.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import com.drvvdev.habittracker.dto.WeeklyDayResponse;
import com.drvvdev.habittracker.dto.WeeklyStatsResponse;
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
import com.drvvdev.habittracker.dto.DailyStatsResponse;
import java.util.ArrayList;
import com.drvvdev.habittracker.dto.DailyHabitResponse;
import java.time.LocalDate;
import com.drvvdev.habittracker.repository.UserRepository;
import java.time.DayOfWeek;

@Service
public class StatsService {
    private final HabitRepository habitRepository;
    private final RecordRepository recordRepository;
    private final HabitService habitService;
    private final UserRepository userRepository;

    public StatsService(HabitRepository habitRepository, RecordRepository recordRepository,
                        HabitService habitService, UserRepository userRepository) {
        this.habitRepository = habitRepository;
        this.recordRepository = recordRepository;
        this.habitService = habitService;
        this.userRepository = userRepository;

    }

    public int getTotalCompletions(Long habitId) {
        habitService.getHabitById(habitId);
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
        habitService.getHabitById(habitId);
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
        habitService.getHabitById(habitId);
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
            }
            previousDate = date;
        }
        return bestStreak;
    }
    public double getCompletionRate(Long habitId) {
        habitService.getHabitById(habitId);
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
    public DailyStatsResponse getDailyStats() {
       String username = SecurityContextHolder.getContext().getAuthentication().getName();
      User user = userRepository.findByUsername(username).orElseThrow();
        List<Habit> habits = habitRepository.findByUser(user);
        List<Record> records = recordRepository.findAll();
        LocalDate today = LocalDate.now();
        ArrayList<DailyHabitResponse> dailyHabits = new ArrayList<>();
        for (Habit habit: habits) {
            DailyHabitResponse dailyHabit = new DailyHabitResponse();
            dailyHabit.setId(habit.getId());
            dailyHabit.setName(habit.getName());
            for (Record record : records) {
                if (record.getHabitId().equals(habit.getId()) &&
                        record.getDate().equals(today)) {
                    dailyHabit.setCompleted(true);
                }

            }
            dailyHabits.add(dailyHabit);
        }
DailyStatsResponse response = new DailyStatsResponse();
response.setDate(today);
response.setHabits(dailyHabits);
return response;
    }
    public WeeklyStatsResponse getWeeklyStats() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        List<Habit> habits = habitRepository.findByUser(user);
        List<Record> records = recordRepository.findAll();
        LocalDate today = LocalDate.now();
        LocalDate startOfWeek = today.with(DayOfWeek.MONDAY);
        List<WeeklyDayResponse> week = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            LocalDate date = startOfWeek.plusDays(i);
            WeeklyDayResponse day = new WeeklyDayResponse();
            day.setDate(date);
            day.setTotalCount(habits.size());
            HashSet<Long> completedHabitIds = new HashSet<>();
            for (Record record : records) {
                if (record.getDate().equals(date)) {
                    for (Habit habit : habits) {
                        if (habit.getId().equals(record.getHabitId())) {
                            completedHabitIds.add(record.getHabitId());
                        }
                    }

                }
            }
            day.setCompletedCount(completedHabitIds.size());
            week.add(day);
                }
        WeeklyStatsResponse weeklyStatsResponse = new WeeklyStatsResponse();
        weeklyStatsResponse.setWeek(week);
        return weeklyStatsResponse;

            }
        }







