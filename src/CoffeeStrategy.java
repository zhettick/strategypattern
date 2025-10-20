public interface CoffeeStrategy {
    void make();
}

class LatteCoffee implements CoffeeStrategy {
    public void make() {
        System.out.println("-- LATTE --");
        System.out.println("Use: espresso, milk, milk foam, sugar (optional)\n");
    }
}

class AmericanoCoffee implements CoffeeStrategy {
    public void make() {
        System.out.println("-- AMERICANO --");
        System.out.println("Use: espresso, hot water, sugar (optional)\n");
    }
}

class CappuccinoCoffee implements CoffeeStrategy {
    public void make() {
        System.out.println("-- CAPPUCCINO --");
        System.out.println("Use: espresso, steamed milk, milk foam, sugar (optional)\n");
    }
}

class CoffeeContext {
    private CoffeeStrategy coffeeStrategy;

    public CoffeeContext(CoffeeStrategy strategy) {
        this.coffeeStrategy = strategy;
    }

    public void setCoffeeStrategy(CoffeeStrategy strategy) {
        this.coffeeStrategy = strategy;
    }

    public void makeCoffee() {
        coffeeStrategy.make();
    }
}