package com.drvvdev.habittracker.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Record {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "habit_id")
    private Long habitId;
    @ManyToOne
    @JoinColumn(name = "habit_id", insertable = false, updatable = false)
    private Habit habit;
    public Record() {
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getHabitId() {
        return habitId;
    }
    public void setHabitId(Long habitId) {
        this.habitId = habitId;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    private LocalDate date;
}
