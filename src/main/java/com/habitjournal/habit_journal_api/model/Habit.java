package com.habitjournal.habit_journal_api.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

/** Habit */
@Data
@Document(collection = "habits")
public class Habit {

    @Id
    private String id;

    private String name;

    List<LogEntry> logEntries = new ArrayList<>();
}
