package com.chronicle.controller;

import com.chronicle.model.DailyNote;
import com.chronicle.service.DailyNoteRetrievalService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class DailyNoteController {
    private final DailyNoteRetrievalService dailyNoteRetrievalService;

    @GetMapping("/{date}")
    public ResponseEntity<DailyNote> getNoteByDate(@PathVariable
                                                   @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                                                   LocalDate date) {
        return ResponseEntity.of(dailyNoteRetrievalService.getNoteByDate(date));
    }

    @GetMapping
    public List<DailyNote> getNotesByDateRange(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate from,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate to
    ) {
        return dailyNoteRetrievalService.getNotesByDateRange(from, to);
    }
}
