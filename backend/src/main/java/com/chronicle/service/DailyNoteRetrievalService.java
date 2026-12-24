package com.chronicle.service;

import com.chronicle.model.DailyNote;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DailyNoteRetrievalService {
    private final JdbcClient jdbcClient;

    public Optional<DailyNote> getNoteByDate(LocalDate date) {
        return jdbcClient.sql("""
            SELECT id, note_date, content
            FROM daily_notes
            WHERE note_date=:date
        """)
                .param("date", date)
                .query(DailyNote.class)
                .optional();
    }

    public List<DailyNote> getNotesByDateRange(LocalDate from,
                                               LocalDate to) {
        return jdbcClient.sql("""
            SELECT id, note_date, content FROM daily_notes
            WHERE note_date BETWEEN :from AND :to
            ORDER BY note_date
            """)
                .param("from", from)
                .param("to", to)
                .query(DailyNote.class)
                .list();

    }
}
