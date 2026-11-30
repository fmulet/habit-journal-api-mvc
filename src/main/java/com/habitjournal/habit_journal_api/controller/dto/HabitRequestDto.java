package com.habitjournal.habit_journal_api.controller.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

/** HabitRequestDto */
@Data
public class HabitRequestDto {

    @NotBlank(message = "Nombre es requerido")
    private String name;

    private List<LocalDateTime> logs;
}
