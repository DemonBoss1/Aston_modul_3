package org.example.proxy;

// 4. Демонстрация работы паттерна Прокси
public class ProxyPatternDemo {
    public static void main(String[] args) {
        System.out.println("=== ПАТТЕРН ПРОКСИ (PROXY) ===\n");

        System.out.println("1. Виртуальный прокси для изображений (ленивая загрузка):");
        System.out.println("Создаем прокси для изображений...");

        Image image1 = ImageProxy.getImage("nature.jpg");
        Image image2 = ImageProxy.getImage("portrait.png");
        Image image3 = ImageProxy.getImage("nature.jpg"); // Должен вернуть тот же прокси

        System.out.println("\nРазмер кэша прокси: " + ImageProxy.getCacheSize());

        System.out.println("\nПервое отображение (должна быть загрузка):");
        image1.display();

        System.out.println("\nВторое отображение (должно быть из памяти):");
        image1.display();

        System.out.println("\nОтображение второго изображения:");
        image2.display();

        System.out.println("\nПолучаем тот же прокси для nature.jpg:");
        image3.display();

        System.out.println("\n2. Защитный прокси для банковского счета:");
    }
}
