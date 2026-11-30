package com.habitjournal.habit_journal_api.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.habitjournal.habit_journal_api.controller.dto.HabitRequestDto;
import com.habitjournal.habit_journal_api.controller.dto.HabitResponseDto;
import com.habitjournal.habit_journal_api.model.Habit;
import com.habitjournal.habit_journal_api.model.LogEntry;
import com.habitjournal.habit_journal_api.repository.HabitRepository;
import com.habitjournal.habit_journal_api.service.exceptions.DuplicateHabitException;

import lombok.RequiredArgsConstructor;

/** HabitService */
@Service
@RequiredArgsConstructor
public class HabitServiceImpl implements HabitService {

    private final HabitRepository habitRepository;

    @Override
    @Transactional
    public HabitResponseDto create(HabitRequestDto requestDto) {
        habitRepository.findByName(requestDto.getName()).ifPresent(habit -> {
            throw new DuplicateHabitException(requestDto.getName());
        });

        Habit newHabit = new Habit();

        newHabit.setName(requestDto.getName());

        if (requestDto.getLogs() != null && !requestDto.getLogs().isEmpty()) {
            for (LocalDateTime logDate : requestDto.getLogs()) {
                LogEntry logEntry = new LogEntry();
                logEntry.setEntryDate(logDate);
                newHabit.getLogEntries().add(logEntry);
            }
        }

        return mapToResponseDto(habitRepository.save(newHabit));
    }

    @Override
    @Transactional(readOnly = true)
    public List<HabitResponseDto> findAll() {
        List<Habit> habits = habitRepository.findAll();
        return habits.stream().map(this::mapToResponseDto).toList();
    }

    private HabitResponseDto mapToResponseDto(Habit habit) {
        List<LocalDateTime> logDates = habit.getLogEntries().stream().map(LogEntry::getEntryDate).toList();
        return new HabitResponseDto(habit.getId(), habit.getName(), logDates);
    }

    @Override
    public List<HabitResponseDto> findHabitsLoggedSince(int days) {
        LocalDateTime sinceDate = LocalDateTime.now().minusDays(days);
        List<Habit> activeHabits = habitRepository.findHabitsLoggedSince(sinceDate);
        return activeHabits.stream().map(this::mapToResponseDto).toList();
    }
}
