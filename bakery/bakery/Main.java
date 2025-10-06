public class Main {
    public static void main(String[] args) {
        Order order = new Order();

        order.addCake(new ChocolateCake());
        order.addCake(new Saying(new VanillaCake(), "PLAIN!"));
        order.addCake(new Saying(new Sprinkles(new VanillaCake()), "FANCY!"));

        // Ajuste: A criação do bolo complexo foi quebrada em múltiplos passos.
        Cake everythingCake = new StrawberryCake();
        everythingCake = new MultiLayered(everythingCake);
        everythingCake = new Sprinkles(everythingCake);
        everythingCake = new Sprinkles(everythingCake); // Granulado duplo
        everythingCake = new Saying(everythingCake, "One of");
        everythingCake = new Saying(everythingCake, "EVERYTHING");
        order.addCake(everythingCake);

        order.printOrder();
    }
}