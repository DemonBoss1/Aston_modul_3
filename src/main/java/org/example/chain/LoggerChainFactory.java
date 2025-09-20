package org.example.chain;

// Фабрика для создания цепочки
class LoggerChainFactory {
    public static Logger createChain() {
        Logger consoleLogger = new ConsoleLogger(LogLevel.INFO, "Консоль");
        Logger fileLogger = new FileLogger(LogLevel.DEBUG, "Файловый");
        Logger databaseLogger = new DatabaseLogger(LogLevel.WARNING, "База данных");
        Logger emailLogger = new EmailLogger(LogLevel.ERROR, "Email", "admin@company.com");
        Logger criticalEmailLogger = new EmailLogger(LogLevel.CRITICAL, "Критический", "ceo@company.com");

        // Настраиваем цепочку: Консоль -> Файл -> База данных -> Email -> Критический Email
        consoleLogger.setNextLogger(fileLogger);
        fileLogger.setNextLogger(databaseLogger);
        databaseLogger.setNextLogger(emailLogger);
        emailLogger.setNextLogger(criticalEmailLogger);

        return consoleLogger;
    }
}
