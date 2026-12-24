package com.chronicle;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.simple.JdbcClient;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

@Slf4j
@SpringBootTest
@Disabled("One-time course dataset initialization")
public class DatasetImportTest {
    @Autowired
    private JdbcClient jdbcClient;

    @Test
    void importDataset() throws IOException {
        Path directory = Path.of("../dataset/notes");

        int imported = 0;
        try (var files = Files.list(directory)) {

            var markdownFiles = files
                    .filter(path -> path.toString().endsWith(".md"))
                    .sorted()
                    .toList();

            for (Path file : markdownFiles) {
                String filename = file.getFileName().toString();
                LocalDate noteDate = LocalDate.parse(
                        filename.replace(".md", "")
                );
                String content = Files.readString(file);

                imported += jdbcClient.sql("""
                        INSERT INTO daily_notes (note_date, content)
                        VALUES (:noteDate, :content)
                        ON CONFLICT (note_date) DO NOTHING
                        """)
                        .param("noteDate", noteDate)
                        .param("content", content)
                        .update();
            }
        }
        log.info("Imported {} notes", imported);
    }

}
