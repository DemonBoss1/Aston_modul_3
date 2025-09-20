package org.example.decorator;

// 3. Базовый декоратор
abstract class CoffeeDecorator implements Coffee {
    protected Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost();
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription();
    }

    @Override
    public String getSize() {
        return decoratedCoffee.getSize();
    }

    @Override
    public void setSize(String size) {
        decoratedCoffee.setSize(size);
    }
}
