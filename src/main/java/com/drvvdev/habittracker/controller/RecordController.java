package com.drvvdev.habittracker.controller;
import org.springframework.http.HttpStatus;
import com.drvvdev.habittracker.dto.RecordResponse;
import com.drvvdev.habittracker.service.RecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habits")
public class RecordController {
    private final RecordService recordService;

    public RecordController(RecordService recordService) {
        this.recordService = recordService;
    }
    @PostMapping("/{habitId}/records")
    @ResponseStatus(HttpStatus.CREATED)
    public RecordResponse createRecord(@PathVariable Long habitId) {
        return recordService.createRecord( habitId);
        }
    @GetMapping("/{habitId}/records")
    public List<RecordResponse> getRecords(@PathVariable Long habitId) {
        return recordService.getRecords(habitId);

    }
    }



