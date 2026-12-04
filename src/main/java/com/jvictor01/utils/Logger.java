package com.jvictor01.utils;

import lombok.Getter;
import lombok.Setter;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;

@Setter
@Getter
public class Logger {

    private static final SimpleDateFormat timestamp =
            new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss", Locale.getDefault());
    private File fileToWriteLogs;
    private FileOutputStream fileOutputStream;

    public Logger() {
        this.fileToWriteLogs = getLogFileToWrite();
        try {
            this.fileOutputStream = new FileOutputStream(this.fileToWriteLogs);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized void log(String text) {
        try {
            String logLine = "[" + timestamp.format(new Date()) + "]" + " " + text + "\r\n";
            fileOutputStream.write(logLine.getBytes());
            fileOutputStream.flush();
        } catch (Exception e) {

        }

    }

    public void logError(String context, Throwable error) {
        String location = Arrays.stream(error.getStackTrace())
                .filter(frame -> frame.getClassName().startsWith("com.jvictor01"))
                .findFirst()
                .map(frame -> " at " + frame)
                .orElse("");

        log("ERROR " + context + ": " + error + location);
    }

    private synchronized File getLogFileToWrite() {
        String exePath = System.getProperty("jpackage.app-path");

        Path logsDirectory = exePath != null
                ? Path.of(exePath).getParent().resolve("logs")
                : Path.of("logs");

        String newTxtLogFilePath = logsDirectory.toAbsolutePath() + "\\" + timestamp.format(new Date());

        try {
            File file = new File(newTxtLogFilePath + ".log");
            file.getParentFile().mkdirs();
            file.createNewFile();
            this.setFileToWriteLogs(file);
            return file;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
