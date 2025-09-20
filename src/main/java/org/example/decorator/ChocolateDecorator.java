package org.example.decorator;

class ChocolateDecorator extends CoffeeDecorator {
    public ChocolateDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 60;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", шоколад";
    }
}
