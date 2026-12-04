package edu.chronicle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LimitTest {

    @TempDir
    Path tempDir;

    private final Clock clock = Clock.fixed(Instant.parse("2023-10-27T10:00:00Z"), ZoneOffset.UTC);

    @Test
    void testLimitReturnsLastNEntries() throws IOException {
        Path file = tempDir.resolve("journal.txt");
        Journal journal = new Journal(file, clock);
        journal.add("Первая");
        journal.add("Вторая");
        journal.add("Третья");
        List<String> result = journal.list(2);
        assertEquals(2, result.size());
        assertTrue(result.get(0).contains("Вторая"));
        assertTrue(result.get(1).contains("Третья"));
    }

    @Test
    void testLimitGreaterThanSizeReturnsAll() throws IOException {
        Path file = tempDir.resolve("journal.txt");
        Journal journal = new Journal(file, clock);
        journal.add("Первая");
        journal.add("Вторая");
        List<String> result = journal.list(5);
        assertEquals(2, result.size());
    }

    @Test
    void testEmptyJournalReturnsEmptyList() throws IOException {
        Path file = tempDir.resolve("journal.txt");
        Journal journal = new Journal(file, clock);
        List<String> result = journal.list(3);
        assertTrue(result.isEmpty());
    }

    @Test
    void testLimitZeroOrNegativeReturnsAll() throws IOException {
        Path file = tempDir.resolve("journal.txt");
        Journal journal = new Journal(file, clock);
        journal.add("Первая");
        List<String> result = journal.list(0);
        assertEquals(1, result.size());
    }
}
