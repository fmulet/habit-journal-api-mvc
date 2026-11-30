package com.habitjournal.habit_journal_api.repository;

import java.time.LocalDateTime;
import java.util.List;

import com.habitjournal.habit_journal_api.model.Habit;

public interface CustomHabitRepository {
    List<Habit> findHabitsLoggedSince(LocalDateTime sinceDate);
}
