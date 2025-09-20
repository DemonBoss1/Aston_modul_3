package org.example.chain;

import java.util.Map;

class ConsoleLogger extends Logger {
    public ConsoleLogger(int level, String name) {
        this.level = level;
        this.name = name;
    }

    @Override
    protected void write(String message, Map<String, String> context) {
        System.out.println("[" + name + "] " + getLevelName(level) + ": " + message);
        if (!context.isEmpty()) {
            System.out.println("  Контекст: " + context);
        }
    }
}
