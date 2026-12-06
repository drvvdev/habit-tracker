package com.drvvdev.habittracker.mapper;

import com.drvvdev.habittracker.dto.HabitResponse;
import com.drvvdev.habittracker.entity.Habit;
import org.springframework.stereotype.Component;

@Component
public class HabitMapper {
    public HabitResponse toResponse(Habit habit) {
        HabitResponse habitResponse = new HabitResponse();
        habitResponse.setDescription(habit.getDescription());
        habitResponse.setTarget(habit.getTarget());
        habitResponse.setId(habit.getId());
        habitResponse.setName(habit.getName());
        habitResponse.setCreatedAt(habit.getCreatedAt());
        return habitResponse;

    }
}
