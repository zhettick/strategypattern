public class Main {
    public static void main(String[] args) {
        CoffeeContext context = new CoffeeContext(new LatteCoffee());
        context.makeCoffee();

        context.setCoffeeStrategy(new AmericanoCoffee());
        context.makeCoffee();

        context.setCoffeeStrategy(new CappuccinoCoffee());
        context.makeCoffee();
    }
}