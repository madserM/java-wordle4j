package ru.yandex.practicum;

import exceptions.LogFileException;


import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogFile implements AutoCloseable {

    private final PrintWriter printWriter;

    public LogFile(PrintWriter printWriter) {
        this.printWriter = printWriter;
    }

    public LogFile() throws LogFileException {
        String nameLogFile = "Log_file";
        String extensionLogFile = "txt";
        String formatDate = "yyyy.MM.dd_HH.mm.ss";

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern(formatDate));
        String logFileName = String.format("%s %s.%s", nameLogFile, timestamp, extensionLogFile);
        try {
            this.printWriter = new PrintWriter(
                    new FileWriter(logFileName, StandardCharsets.UTF_8, true)
            );
        } catch (IOException e) {
            throw new LogFileException("Ошибка при создании лог-файла: " + logFileName);
        }
    }

    public void addRecord(String message) throws LogFileException {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        printWriter.printf("%s: %s\n", time, message);
    }

    @Override
    public void close() {
        printWriter.close();
    }
}
