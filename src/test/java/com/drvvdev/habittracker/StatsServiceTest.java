package com.drvvdev.habittracker;

import com.drvvdev.habittracker.entity.Habit;
import com.drvvdev.habittracker.service.StatsService;
import com.drvvdev.habittracker.repository.RecordRepository;
import com.drvvdev.habittracker.repository.HabitRepository;
import com.drvvdev.habittracker.entity.Record;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.Optional;
import java.time.LocalDate;
import java.util.List;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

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



    }


