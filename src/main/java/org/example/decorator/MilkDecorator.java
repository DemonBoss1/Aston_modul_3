package org.example.decorator;

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        double baseCost = super.getCost();
        double sizeMultiplier = getSizeMultiplier();
        return baseCost + (50 * sizeMultiplier);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", молоко";
    }

    private double getSizeMultiplier() {
        return switch (getSize()) {
            case "small" -> 0.8;
            case "large" -> 1.2;
            default -> 1.0;
        };
    }
}
