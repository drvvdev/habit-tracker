package com.drvvdev.habittracker;

import com.drvvdev.habittracker.dto.DailyStatsResponse;
import com.drvvdev.habittracker.entity.Habit;
import com.drvvdev.habittracker.service.StatsService;
import com.drvvdev.habittracker.repository.RecordRepository;
import com.drvvdev.habittracker.repository.HabitRepository;
import com.drvvdev.habittracker.entity.Record;
import com.drvvdev.habittracker.dto.WeeklyStatsResponse;
import java.time.DayOfWeek;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.Optional;
import java.time.LocalDate;
import java.util.List;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import java.time.DayOfWeek;
import com.drvvdev.habittracker.dto.WeeklyStatsResponse;

public class StatsServiceTest {

    @Test
    public void currentStreakCountsConsecutiveDays() {

        RecordRepository recordRepository = Mockito.mock(RecordRepository.class);
       HabitRepository habitRepository = Mockito.mock(HabitRepository.class);
       StatsService statsService = new StatsService(habitRepository, recordRepository);
       Record record = new Record();
       record.setHabitId(1L);
       record.setDate(LocalDate.now());
        Record record1 = new Record();
        record1.setHabitId(1L);
       record1.setDate(LocalDate.now().minusDays(1));
        Record record2 = new Record();
        record2.setHabitId(1L);
        record2.setDate(LocalDate.now().minusDays(2));
        Mockito.when(recordRepository.findAll()).thenReturn(List.of(record1,record2,record));
        assertEquals(3, statsService.getCurrentStreak(1L));
    }
    @Test
    public void currentStreakStopsAfterMissingDay() {

        RecordRepository recordRepository = Mockito.mock(RecordRepository.class);
        HabitRepository habitRepository = Mockito.mock(HabitRepository.class);
        StatsService statsService = new StatsService(habitRepository, recordRepository);
        Record record = new Record();
        record.setHabitId(1L);
        record.setDate(LocalDate.now());

        Record record2 = new Record();
        record2.setHabitId(1L);
        record2.setDate(LocalDate.now().minusDays(2));
        Mockito.when(recordRepository.findAll()).thenReturn(List.of(record2,record));
        assertEquals(1, statsService.getCurrentStreak(1L));
    }
    @Test
    public void bestStreakFindsLongestSeries() {
        RecordRepository recordRepository = Mockito.mock(RecordRepository.class);
        HabitRepository habitRepository = Mockito.mock(HabitRepository.class);
        StatsService statsService = new StatsService(habitRepository, recordRepository);
        Record record = new Record();
        record.setHabitId(1L);
        record.setDate(LocalDate.now());
        Record record1 = new Record();
        record1.setHabitId(1L);
        record1.setDate(LocalDate.now().minusDays(1));
        Record record2 = new Record();
        record2.setHabitId(1L);
        record2.setDate(LocalDate.now().minusDays(3));
        Record record3 = new Record();
        record3.setHabitId(1L);
        record3.setDate(LocalDate.now().minusDays(4));
        Record record4 = new Record();
        record4.setHabitId(1L);
        record4.setDate(LocalDate.now().minusDays(5));
        Mockito.when(recordRepository.findAll()).thenReturn(List.of(record1,record2,record,record3,record4));
        assertEquals(3, statsService.getBestStreak(1L));
    }
    @Test
    public void completionRateCalculatesPercentage(){
        RecordRepository recordRepository = Mockito.mock(RecordRepository.class);
        HabitRepository habitRepository = Mockito.mock(HabitRepository.class);
        StatsService statsService = new StatsService(habitRepository, recordRepository);
        Habit habit = new Habit();
        habit.setId(1L);
        habit.setCreatedAt(LocalDateTime.now().minusDays(4));
        Mockito.when(habitRepository.findById(1L)).thenReturn(Optional.of(habit));
        Record record = new Record();
        record.setHabitId(1L);
        record.setDate(LocalDate.now());
        Record record1 = new Record();
        record1.setHabitId(1L);
        record1.setDate(LocalDate.now().minusDays(1));
        Record record2 = new Record();
        record2.setHabitId(1L);
        record2.setDate(LocalDate.now().minusDays(3));
        Mockito.when(recordRepository.findAll()).thenReturn(List.of(record, record1, record2));
        assertEquals(60.0,statsService.getCompletionRate(1L));
    }
    @Test
    public void totalCompletionsCountsOnlyMatchingHabit() {
        Record record = new Record();
        record.setHabitId(1L);
        record.setDate(LocalDate.now());
        Record record1 = new Record();
        record1.setHabitId(1L);
        record1.setDate(LocalDate.now().minusDays(1));
        Record record2 = new Record();
        record2.setHabitId(2L);
        record2.setDate(LocalDate.now().minusDays(3));
        RecordRepository recordRepository = Mockito.mock(RecordRepository.class);
        HabitRepository habitRepository = Mockito.mock(HabitRepository.class);
        StatsService statsService = new StatsService(habitRepository, recordRepository);
        Mockito.when(recordRepository.findAll()).thenReturn(List.of(record1,record,record2));
        assertEquals(2, statsService.getTotalCompletions(1L));
    }
    @Test
    public void getDailyStats() {
        RecordRepository recordRepository = Mockito.mock(RecordRepository.class);
        HabitRepository habitRepository = Mockito.mock(HabitRepository.class);
        StatsService statsService = new StatsService(habitRepository, recordRepository);
        Record record = new Record();
        record.setHabitId(1L);
        record.setDate(LocalDate.now());
        Habit habit1 = new Habit();
        habit1.setId(1L);
        habit1.setName("learn java");
        Habit habit2 = new Habit();
        habit2.setName("jerk");
        habit2.setId(2L);
        Mockito.when(habitRepository.findAll()).thenReturn(List.of(habit1, habit2));
        Mockito.when(recordRepository.findAll()).thenReturn(List.of(record));
        DailyStatsResponse result = statsService.getDailyStats();
        assertEquals(LocalDate.now(), result.getDate());
        assertEquals(2, result.getHabits().size());
        assertEquals(true, result.getHabits().get(0).isCompleted());
        assertEquals(false, result.getHabits().get(1).isCompleted());
    }
    @Test
    public void getWeeklyStats() {
        RecordRepository recordRepository = Mockito.mock(RecordRepository.class);
        HabitRepository habitRepository = Mockito.mock(HabitRepository.class);
        StatsService statsService = new StatsService(habitRepository, recordRepository);
        Record record = new Record();
        record.setHabitId(1L);
        record.setDate(LocalDate.now().with(DayOfWeek.MONDAY));
        Record record1 = new Record();
        record1.setHabitId(2L);
        record1.setDate(LocalDate.now().with(DayOfWeek.MONDAY).plusDays(1));
        Mockito.when(recordRepository.findAll()).thenReturn(List.of(record, record1));
        Habit habit1 = new Habit();
        habit1.setId(1L);
        habit1.setName("learn java");
        Habit habit2 = new Habit();
        habit2.setName("jerk");
        habit2.setId(2L);
        Mockito.when(habitRepository.findAll()).thenReturn(List.of(habit1,habit2));
        WeeklyStatsResponse result = statsService.getWeeklyStats();
        assertEquals(7, result.getWeek().size());
        assertEquals(1, result.getWeek().get(0).getCompletedCount());
        assertEquals(1, result.getWeek().get(1).getCompletedCount());
        assertEquals(2, result.getWeek().get(0).getTotalCount());
    }



    }


