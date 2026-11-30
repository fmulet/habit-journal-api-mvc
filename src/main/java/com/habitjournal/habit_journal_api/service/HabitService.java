package com.habitjournal.habit_journal_api.service;

import java.util.List;

import com.habitjournal.habit_journal_api.controller.dto.HabitRequestDto;
import com.habitjournal.habit_journal_api.controller.dto.HabitResponseDto;

/** HabitService */
public interface HabitService {
    HabitResponseDto create(HabitRequestDto requestDto);

    List<HabitResponseDto> findAll();

    List<HabitResponseDto> findHabitsLoggedSince(int days);
}
