package org.example.decorator;

class IceDecorator extends CoffeeDecorator {
    public IceDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 15;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", лёд";
    }
}
