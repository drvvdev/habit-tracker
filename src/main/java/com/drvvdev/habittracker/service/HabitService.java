package com.drvvdev.habittracker.service;

import com.drvvdev.habittracker.dto.HabitRequest;
import com.drvvdev.habittracker.dto.HabitResponse;
import com.drvvdev.habittracker.entity.Habit;
import com.drvvdev.habittracker.repository.HabitRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.drvvdev.habittracker.mapper.HabitMapper;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.drvvdev.habittracker.entity.User;
import com.drvvdev.habittracker.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;

@Service

public class HabitService {

    private final UserRepository userRepository;

    private static final Logger log = LoggerFactory.getLogger(HabitService.class);
    private final HabitRepository habitRepository;
    private final HabitMapper habitMapper;
    public HabitService(HabitRepository habitRepository, HabitMapper habitMapper, UserRepository userRepository) {
        this.habitRepository = habitRepository;
        this.habitMapper = habitMapper;
        this.userRepository = userRepository;
    }

    public List<HabitResponse> getHabits() {
       String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        ArrayList <HabitResponse> responses = new ArrayList<>();
        for (Habit habit : habitRepository.findByUser(user)) {
            responses.add(habitMapper.toResponse(habit));
        }
        return responses;
    }
    public HabitResponse createHabit(HabitRequest habit) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        Habit newhabit = new Habit();
        newhabit.setName(habit.getName());
        newhabit.setDescription(habit.getDescription());
        newhabit.setTarget(habit.getTarget());
        newhabit.setCreatedAt(LocalDateTime.now());
        newhabit.setUser(user);
        habitRepository.save(newhabit);
        log.info("создана привычка с айди {}", newhabit.getId());
        return habitMapper.toResponse(newhabit);
    }

    public HabitResponse getHabitById(Long id) {
        Habit habit = habitRepository.findById(id).orElseThrow(() -> new  ResponseStatusException(HttpStatus.NOT_FOUND));
String username = SecurityContextHolder.getContext().getAuthentication().getName();
User user = userRepository.findByUsername(username).orElseThrow();
if (! habit.getUser().getId().equals(user.getId())) {
    throw new ResponseStatusException(HttpStatus.NOT_FOUND);
}
        return habitMapper.toResponse(habit);
    }

    public void deleteHabit(Long id) {
        getHabitById(id);
    habitRepository.deleteById(id);
        log.info("привычка удалена с айди {}", id);
    }

    public HabitResponse updateHabit(Long id, HabitRequest habit) {
getHabitById(id);
        Habit existingHabit = habitRepository.findById(id).orElseThrow(() -> new  ResponseStatusException(HttpStatus.NOT_FOUND));

        existingHabit.setName(habit.getName());
        existingHabit.setDescription(habit.getDescription());
        existingHabit.setTarget(habit.getTarget());
        habitRepository.save(existingHabit);
        log.info("привычка обновлена с айди {}",id);
        return habitMapper.toResponse(existingHabit);
    }
}


