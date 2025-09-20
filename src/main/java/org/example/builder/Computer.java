package org.example.builder;

import java.util.ArrayList;
import java.util.List;

class Computer {
    // Обязательные параметры
    private final String motherboard;
    private final String processor;
    private final String ram;

    // Опциональные параметры
    private final String graphicsCard;
    private final String storage;
    private final String powerSupply;
    private final String coolingSystem;
    private final List<String> peripherals;
    private final boolean rgbLighting;
    private final String operatingSystem;

    // Приватный конструктор
    private Computer(ComputerBuilder builder) {
        this.motherboard = builder.motherboard;
        this.processor = builder.processor;
        this.ram = builder.ram;
        this.graphicsCard = builder.graphicsCard;
        this.storage = builder.storage;
        this.powerSupply = builder.powerSupply;
        this.coolingSystem = builder.coolingSystem;
        this.peripherals = builder.peripherals;
        this.rgbLighting = builder.rgbLighting;
        this.operatingSystem = builder.operatingSystem;
    }

    // Геттеры
    public String getMotherboard() {
        return motherboard;
    }

    public String getProcessor() {
        return processor;
    }

    public String getRam() {
        return ram;
    }

    public String getGraphicsCard() {
        return graphicsCard;
    }

    public String getStorage() {
        return storage;
    }

    public String getPowerSupply() {
        return powerSupply;
    }

    public String getCoolingSystem() {
        return coolingSystem;
    }

    public List<String> getPeripherals() {
        return new ArrayList<>(peripherals);
    }

    public boolean hasRgbLighting() {
        return rgbLighting;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("💻 КОМПЬЮТЕР:\n");
        sb.append("  Материнская плата: ").append(motherboard).append("\n");
        sb.append("  Процессор: ").append(processor).append("\n");
        sb.append("  Оперативная память: ").append(ram).append("\n");

        if (graphicsCard != null) {
            sb.append("  Видеокарта: ").append(graphicsCard).append("\n");
        }
        if (storage != null) {
            sb.append("  Накопитель: ").append(storage).append("\n");
        }
        if (powerSupply != null) {
            sb.append("  Блок питания: ").append(powerSupply).append("\n");
        }
        if (coolingSystem != null) {
            sb.append("  Система охлаждения: ").append(coolingSystem).append("\n");
        }
        if (!peripherals.isEmpty()) {
            sb.append("  Периферия: ").append(String.join(", ", peripherals)).append("\n");
        }
        if (rgbLighting) {
            sb.append("  🌈 RGB подсветка: Да\n");
        }
        if (operatingSystem != null) {
            sb.append("  ОС: ").append(operatingSystem).append("\n");
        }

        sb.append("  Стоимость: ~").append(calculatePrice()).append(" руб.\n");
        return sb.toString();
    }

    private int calculatePrice() {
        int price = 50000; // Базовая цена

        if (processor.contains("i9") || processor.contains("Ryzen 9")) price += 30000;
        else if (processor.contains("i7") || processor.contains("Ryzen 7")) price += 20000;

        if (ram.contains("32GB")) price += 15000;
        else if (ram.contains("16GB")) price += 8000;

        if (graphicsCard != null) {
            if (graphicsCard.contains("RTX 4")) price += 80000;
            else if (graphicsCard.contains("RTX 3")) price += 50000;
        }

        if (rgbLighting) price += 5000;

        return price;
    }

    // Статический метод для получения строителя
    public static ComputerBuilder builder(String motherboard, String processor, String ram) {
        return new ComputerBuilder(motherboard, processor, ram);
    }

    // Встроенный класс-строитель
    public static class ComputerBuilder {
        // Обязательные параметры
        private final String motherboard;
        private final String processor;
        private final String ram;

        // Опциональные параметры с значениями по умолчанию
        private String graphicsCard;
        private String storage = "1TB HDD";
        private String powerSupply;
        private String coolingSystem = "Стандартное охлаждение";
        private List<String> peripherals = new ArrayList<>();
        private boolean rgbLighting = false;
        private String operatingSystem;

        // Конструктор с обязательными параметрами
        public ComputerBuilder(String motherboard, String processor, String ram) {
            this.motherboard = motherboard;
            this.processor = processor;
            this.ram = ram;
        }

        // Методы для установки опциональных параметров (fluent interface)
        public ComputerBuilder graphicsCard(String graphicsCard) {
            this.graphicsCard = graphicsCard;
            return this;
        }

        public ComputerBuilder storage(String storage) {
            this.storage = storage;
            return this;
        }

        public ComputerBuilder powerSupply(String powerSupply) {
            this.powerSupply = powerSupply;
            return this;
        }

        public ComputerBuilder coolingSystem(String coolingSystem) {
            this.coolingSystem = coolingSystem;
            return this;
        }

        public ComputerBuilder addPeripheral(String peripheral) {
            this.peripherals.add(peripheral);
            return this;
        }

        public ComputerBuilder addPeripherals(List<String> peripherals) {
            this.peripherals.addAll(peripherals);
            return this;
        }

        public ComputerBuilder rgbLighting(boolean rgbLighting) {
            this.rgbLighting = rgbLighting;
            return this;
        }

        public ComputerBuilder operatingSystem(String operatingSystem) {
            this.operatingSystem = operatingSystem;
            return this;
        }

        // Метод построения объекта
        public Computer build() {
            // Валидация обязательных параметров
            if (motherboard == null || motherboard.trim().isEmpty()) {
                throw new IllegalArgumentException("Материнская плата обязательна");
            }
            if (processor == null || processor.trim().isEmpty()) {
                throw new IllegalArgumentException("Процессор обязателен");
            }
            if (ram == null || ram.trim().isEmpty()) {
                throw new IllegalArgumentException("Оперативная память обязательна");
            }

            return new Computer(this);
        }
    }
}
