package com.habitjournal.habit_journal_api.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.habitjournal.habit_journal_api.model.Habit;

/** HabitRepository */
@Repository
public interface HabitRepository extends MongoRepository<Habit, Long>, CustomHabitRepository {

    Optional<Habit> findByName(String name);

}
