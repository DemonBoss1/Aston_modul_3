package org.example.decorator;

class SizeDecorator extends CoffeeDecorator {
    private String size;

    public SizeDecorator(Coffee coffee, String size) {
        super(coffee);
        this.size = size;
        coffee.setSize(size);
    }

    @Override
    public double getCost() {
        double baseCost = super.getCost();
        return switch (size) {
            case "small" -> baseCost * 0.8;
            case "large" -> baseCost * 1.3;
            default -> baseCost;
        };
    }

    @Override
    public String getDescription() {
        String sizeName = switch (size) {
            case "small" -> "маленький";
            case "medium" -> "средний";
            case "large" -> "большой";
            default -> size;
        };
        return sizeName + " " + super.getDescription();
    }

    @Override
    public String getSize() {
        return size;
    }
}
