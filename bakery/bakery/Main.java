public class Main {
    public static void main(String[] args) {
        Order order = new Order();

        order.addCake(new ChocolateCake());
        order.addCake(new Saying(new VanillaCake(), "PLAIN!"));
        order.addCake(new Saying(new Sprinkles(new VanillaCake()), "FANCY!"));

        // A IA gerou esta linha única, que é funcional mas pouco legível.
        order.addCake(new Saying(new Saying(new Sprinkles(new Sprinkles(new MultiLayered(new StrawberryCake()))), "One of"), "EVERYTHING"));

        order.printOrder();
    }
}