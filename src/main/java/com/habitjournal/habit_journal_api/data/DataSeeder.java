package com.habitjournal.habit_journal_api.data;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

import com.habitjournal.habit_journal_api.model.Habit;
import com.habitjournal.habit_journal_api.model.LogEntry;
import com.habitjournal.habit_journal_api.repository.HabitRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final HabitRepository habitRepository;
    private final MongoTemplate mongoTemplate;

    @Override
    public void run(String... args) throws Exception {

        mongoTemplate.dropCollection(Habit.class);

        Habit habit = new Habit();
        habit.setName("Aprender Arquitectura");

        // Simulamos que cumplimos el hábito hoy y hace 2 días
        LogEntry log1 = new LogEntry();
        log1.setEntryDate(LocalDateTime.now().minusDays(2));

        LogEntry log2 = new LogEntry();
        log2.setEntryDate(LocalDateTime.now());

        // Añadimos a la lista del padre
        habit.getLogEntries().addAll(List.of(log1, log2));

        // Guardamos (el CascadeType.ALL guardará los registros también)
        habitRepository.save(habit);

        System.out.println("✅ Datos de prueba cargados!");

    }
}
