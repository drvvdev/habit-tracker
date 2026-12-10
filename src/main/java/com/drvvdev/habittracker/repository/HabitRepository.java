package com.drvvdev.habittracker.repository;
import com.drvvdev.habittracker.entity.Habit;
import org.springframework.data.jpa.repository.JpaRepository;
import com.drvvdev.habittracker.entity.User;
import java.util.List;
    public interface HabitRepository extends JpaRepository<Habit, Long> {
      public List<Habit> findByUser(User user);

      }

