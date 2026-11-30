package com.habitjournal.habit_journal_api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.habitjournal.habit_journal_api.controller.dto.HabitRequestDto;
import com.habitjournal.habit_journal_api.controller.dto.HabitResponseDto;
import com.habitjournal.habit_journal_api.service.HabitService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/** HabitController */
@RestController
@RequestMapping("/api/v1/habits")
@RequiredArgsConstructor
public class HabitController {

    private final HabitService habitService;

    @PostMapping
    public ResponseEntity<HabitResponseDto> create(@Valid @RequestBody HabitRequestDto habitRequestDto) {
        HabitResponseDto createdHabit = habitService.create(habitRequestDto);

        return new ResponseEntity<>(createdHabit, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<HabitResponseDto>> findAll() {
        List<HabitResponseDto> habits = habitService.findAll();

        return new ResponseEntity<>(habits, HttpStatus.OK);
    }

    @GetMapping("/active")
    public ResponseEntity<List<HabitResponseDto>> getActiveHabits(@RequestParam(defaultValue = "7") int days) {
        return ResponseEntity.ok(habitService.findHabitsLoggedSince(days));
    }
}
