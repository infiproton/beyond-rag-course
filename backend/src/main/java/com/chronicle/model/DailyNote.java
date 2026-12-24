package com.chronicle.model;

import java.time.LocalDate;

public record DailyNote(
        long id,
        LocalDate noteDate,
        String content
) {
}
