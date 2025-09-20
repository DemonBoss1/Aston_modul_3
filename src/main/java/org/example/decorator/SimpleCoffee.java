package org.example.decorator;

// 2. Конкретный компонент
class SimpleCoffee implements Coffee {
    private String size = "medium";

    @Override
    public double getCost() {
        return 100; // Базовая стоимость
    }

    @Override
    public String getDescription() {
        return "Простой кофе";
    }

    @Override
    public String getSize() {
        return size;
    }

    @Override
    public void setSize(String size) {
        this.size = size;
    }
}
