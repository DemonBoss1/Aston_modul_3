package org.example.chain;

import java.util.Map;

class EmailLogger extends Logger {
    private String adminEmail;

    public EmailLogger(int level, String name, String adminEmail) {
        this.level = level;
        this.name = name;
        this.adminEmail = adminEmail;
    }

    @Override
    protected void write(String message, Map<String, String> context) {
        System.out.println("📧 [" + name + "] Отправка email администратору " + adminEmail +
                ": " + getLevelName(level) + " - " + message);
        if (!context.isEmpty()) {
            System.out.println("  🚨 Критическая информация: " + context);
        }
    }
}
