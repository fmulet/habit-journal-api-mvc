package com.habitjournal.habit_journal_api.controller.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

/** HabitResponseDto */
@Data
@AllArgsConstructor
public class HabitResponseDto {

    private String id;
    private String name;
    private List<LocalDateTime> logs;
}
