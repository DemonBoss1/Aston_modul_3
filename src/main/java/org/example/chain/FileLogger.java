package org.example.chain;

import java.util.Map;

class FileLogger extends Logger {
    public FileLogger(int level, String name) {
        this.level = level;
        this.name = name;
    }

    @Override
    protected void write(String message, Map<String, String> context) {
        System.out.println("💾 [" + name + "] Запись в файл: " + getLevelName(level) + " - " + message);
        if (!context.isEmpty()) {
            System.out.println("  📋 Метаданные: " + context);
        }
    }
}
