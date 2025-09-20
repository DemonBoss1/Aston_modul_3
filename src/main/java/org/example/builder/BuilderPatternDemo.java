package org.example.builder;

// Демонстрация работы паттерна Строитель
public class BuilderPatternDemo {
    public static void main(String[] args) {
        System.out.println("=== ПАТТЕРН СТРОИТЕЛЬ (BUILDER) ===\n");

        System.out.println("1. Игровой компьютер высокого класса:");
        Computer gamingPC = Computer.builder("ASUS ROG Strix Z790", "Intel Core i9-13900K", "32GB DDR5")
                .graphicsCard("NVIDIA RTX 4090")
                .storage("2TB NVMe SSD")
                .powerSupply("1000W Gold")
                .coolingSystem("Water cooling 360mm")
                .addPeripheral("Mechanical keyboard")
                .addPeripheral("Gaming mouse")
                .addPeripheral("4K monitor")
                .rgbLighting(true)
                .operatingSystem("Windows 11 Pro")
                .build();

        System.out.println(gamingPC);

        System.out.println("2. Офисный компьютер:");
        Computer officePC = Computer.builder("Gigabyte B660", "Intel Core i5-12400", "16GB DDR4")
                .storage("512GB SSD")
                .powerSupply("550W Bronze")
                .addPeripheral("Basic keyboard")
                .addPeripheral("Office mouse")
                .addPeripheral("Full HD monitor")
                .operatingSystem("Windows 10 Pro")
                .build();

        System.out.println(officePC);

        System.out.println("3. Бюджетный компьютер:");
        Computer budgetPC = Computer.builder("ASRock H610", "Intel Core i3-12100", "8GB DDR4")
                .storage("256GB SSD")
                .build();

        System.out.println(budgetPC);
    }
}