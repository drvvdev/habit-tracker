package com.drvvdev.habittracker;

import com.drvvdev.habittracker.dto.RecordResponse;
import com.drvvdev.habittracker.service.HabitService;
import com.drvvdev.habittracker.service.RecordService;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.drvvdev.habittracker.repository.RecordRepository;
import org.mockito.Mockito;
import com.drvvdev.habittracker.entity.Record;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class RecordServiceTest {
    @Test
    public void shouldCreateRecord() {
        RecordRepository recordRepository = Mockito.mock(RecordRepository.class);
        Mockito.when(recordRepository.save(Mockito.any(Record.class))).thenAnswer(invocationOnMock -> {
            Record savedRecord = invocationOnMock.getArgument(0);
            savedRecord.setId(1L);
            return savedRecord;
        });
        HabitService habitService = Mockito.mock(HabitService.class);
        RecordService recordService = new RecordService(recordRepository, habitService);
        RecordResponse createdRecord = recordService.createRecord(5L);
        assertEquals(1L, createdRecord.getId());
        assertEquals(5L, createdRecord.getHabitId());
    }

    @Test
    public void shouldGetOnlyRecordsForHabit() {
        HabitService habitService = Mockito.mock(HabitService.class);
        RecordRepository recordRepository = Mockito.mock(RecordRepository.class);
        ArrayList<Record> records = new ArrayList<>();
        RecordService recordService = new RecordService(recordRepository, habitService);
        Mockito.when(recordRepository.save(Mockito.any(Record.class))).thenAnswer(invocationOnMock -> {
            Record savedRecord = invocationOnMock.getArgument(0);
            savedRecord.setId((long) records.size() + 1);
            records.add(savedRecord);
            return savedRecord;
        });
        Mockito.when(recordRepository.findAll()).thenReturn(records);
        recordService.createRecord(5L);
        recordService.createRecord(5L);
        recordService.createRecord(7L);
        List<RecordResponse> habitRecords = recordService.getRecords(5L);
        assertEquals(2, habitRecords.size());
        assertEquals(5L, habitRecords.get(0).getHabitId());
    }

    @Test
    public void shouldNotCreateRecordForAnotherUsersHabit() {
        HabitService habitService = Mockito.mock(HabitService.class);
        RecordRepository recordRepository = Mockito.mock(RecordRepository.class);
        RecordService recordService = new RecordService(recordRepository, habitService);
        Mockito.when(habitService.getHabitById(5L)).
                thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND));
        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> recordService.createRecord(5L));
        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());

    }

    @Test
    public void shouldNotGetRecordsForAnotherUsersHabit() {
        HabitService habitService = Mockito.mock(HabitService.class);
        RecordRepository recordRepository = Mockito.mock(RecordRepository.class);
        RecordService recordService = new RecordService(recordRepository, habitService);
        Mockito.when(habitService.getHabitById(5L)).
                thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND));
        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> recordService.getRecords(5L));
        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }
}
