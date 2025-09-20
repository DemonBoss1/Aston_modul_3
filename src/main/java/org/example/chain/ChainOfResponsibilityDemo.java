package org.example.chain;

import java.util.HashMap;
import java.util.Map;

// Демонстрация работы паттерна
public class ChainOfResponsibilityDemo {
    public static void main(String[] args) {
        Logger loggerChain = LoggerChainFactory.createChain();

        System.out.println("=== ЦЕПОЧКА ОБЯЗАННОСТЕЙ ДЛЯ СИСТЕМЫ ЛОГГИРОВАНИЯ ===\n");

        // Создаем контекст с дополнительной информацией
        Map<String, String> context = new HashMap<>();
        context.put("user", "ivanov");
        context.put("ip", "192.168.1.100");
        context.put("session_id", "abc123");

        System.out.println("1. Информационное сообщение:");
        loggerChain.logMessage(LogLevel.INFO, "Пользователь вошел в систему", context);

        System.out.println("\n2. Отладочное сообщение:");
        context.put("action", "просмотр товаров");
        context.put("page", "catalog");
        loggerChain.logMessage(LogLevel.DEBUG, "Запрос к каталогу товаров", context);

        System.out.println("\n3. Предупреждение:");
        context.clear();
        context.put("reason", "медленный ответ");
        context.put("response_time", "2.5s");
        loggerChain.logMessage(LogLevel.WARNING, "Медленный ответ API", context);

        System.out.println("\n4. Ошибка:");
        context.clear();
        context.put("error_code", "500");
        context.put("endpoint", "/api/orders");
        context.put("stack_trace", "NullPointerException...");
        loggerChain.logMessage(LogLevel.ERROR, "Внутренняя ошибка сервера", context);

        System.out.println("\n5. Критическая ошибка:");
        context.clear();
        context.put("system", "payment gateway");
        context.put("transaction_id", "txn_789012");
        context.put("amount", "10000.00 RUB");
        loggerChain.logMessage(LogLevel.CRITICAL, "Сбой платежной системы!", context);

        System.out.println("\n6. Сообщение с неизвестным уровнем:");
        loggerChain.logMessage(99, "Неизвестный уровень логирования");
    }
}