package org.example.chain;

import java.util.Map;

class DatabaseLogger extends Logger {
    public DatabaseLogger(int level, String name) {
        this.level = level;
        this.name = name;
    }

    @Override
    protected void write(String message, Map<String, String> context) {
        System.out.println("🗄️ [" + name + "] Запись в базу данных: " + getLevelName(level) + " - " + message);
        if (!context.isEmpty()) {
            System.out.println("  📊 Статистика: " + context);
        }
    }
}
