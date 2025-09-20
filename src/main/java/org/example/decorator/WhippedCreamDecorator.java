package org.example.decorator;

class WhippedCreamDecorator extends CoffeeDecorator {
    public WhippedCreamDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        double baseCost = super.getCost();
        double sizeMultiplier = getSizeMultiplier();
        return baseCost + (70 * sizeMultiplier);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", взбитые сливки";
    }

    private double getSizeMultiplier() {
        return switch (getSize()) {
            case "small" -> 0.7;
            case "large" -> 1.3;
            default -> 1.0;
        };
    }
}
