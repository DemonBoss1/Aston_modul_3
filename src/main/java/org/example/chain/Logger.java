package org.example.chain;

import java.util.HashMap;
import java.util.Map;

// Базовый абстрактный обработчик
abstract class Logger {
    protected Logger nextLogger;
    protected int level;
    protected String name;

    public void setNextLogger(Logger nextLogger) {
        this.nextLogger = nextLogger;
    }

    public void logMessage(int level, String message, Map<String, String> context) {
        if (this.level <= level) {
            write(message, context);
        }
        if (nextLogger != null) {
            nextLogger.logMessage(level, message, context);
        }
    }

    public void logMessage(int level, String message) {
        logMessage(level, message, new HashMap<>());
    }

    abstract protected void write(String message, Map<String, String> context);

    protected String getLevelName(int level) {
        switch (level) {
            case LogLevel.INFO:
                return "INFO";
            case LogLevel.DEBUG:
                return "DEBUG";
            case LogLevel.WARNING:
                return "WARNING";
            case LogLevel.ERROR:
                return "ERROR";
            case LogLevel.CRITICAL:
                return "CRITICAL";
            default:
                return "UNKNOWN";
        }
    }
}
