package org.example.decorator;

// 4. Демонстрация работы паттерна Декоратор
public class DecoratorPatternDemo {
    public static void main(String[] args) {
        System.out.println("=== ПАТТЕРН ДЕКОРАТОР (DECORATOR) ===\n");

        System.out.println("1. Декораторы для кофе:");

        // Простой кофе
        Coffee coffee = new SimpleCoffee();
        printCoffee("Простой кофе", coffee);

        // Кофе с молоком и сахаром
        Coffee coffeeWithMilkAndSugar = new SugarDecorator(new MilkDecorator(new SimpleCoffee()));
        printCoffee("Кофе с молоком и сахаром", coffeeWithMilkAndSugar);

        // Кофе премиум
        Coffee premiumCoffee = new WhippedCreamDecorator(
                new ChocolateDecorator(
                        new CinnamonDecorator(
                                new MilkDecorator(new SimpleCoffee())
                        )
                )
        );
        printCoffee("Премиум кофе", premiumCoffee);

        // Ледяной кофе
        Coffee icedCoffee = new IceDecorator(
                new ChocolateDecorator(
                        new WhippedCreamDecorator(new SimpleCoffee())
                )
        );
        printCoffee("Ледяной кофе", icedCoffee);

        System.out.println("\n2. Кофе разных размеров:");
        Coffee smallCoffee = new SizeDecorator(new SimpleCoffee(), "small");
        printCoffee("Маленький кофе", smallCoffee);

        Coffee largeCoffeeWithExtras = new SizeDecorator(
                new WhippedCreamDecorator(
                        new ChocolateDecorator(new SimpleCoffee())
                ), "large"
        );
        printCoffee("Большой кофе с добавками", largeCoffeeWithExtras);

        // Комбинация размера и добавок
        Coffee customCoffee = new SizeDecorator(
                new SugarDecorator(
                        new MilkDecorator(
                                new CinnamonDecorator(new SimpleCoffee())
                        )
                ), "small"
        );
        printCoffee("Кастомный кофе", customCoffee);
    }

    private static void printCoffee(String name, Coffee coffee) {
        System.out.printf("☕ %-25s: %-40s %5.0f руб.\n",
                name, coffee.getDescription(), coffee.getCost());
    }
}
