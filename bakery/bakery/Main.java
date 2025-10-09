public class Main {
    public static void main(String[] args) {
        // Criação de um pedido (lista de bolos)
        Order order = new Order();

        // Adiciona um bolo de chocolate simples
        order.addCake(new ChocolateCake());

        // Adiciona um bolo de baunilha com um dizer personalizado
        order.addCake(new Saying(new VanillaCake(), "PLAIN!"));
       
        // Adiciona um bolo de baunilha com granulado e um dizer
        order.addCake(new Saying(new Sprinkles(new VanillaCake()), "FANCY!"));

        // Criação passo a passo de um bolo complexo (exemplo do exercício)
        Cake everythingCake = new StrawberryCake(); // bolo base
        everythingCake = new MultiLayered(everythingCake); // adiciona múltiplas camadas
        everythingCake = new Sprinkles(everythingCake); // adiciona granulado
        everythingCake = new Sprinkles(everythingCake); // Granulado duplo
        everythingCake = new Saying(everythingCake, "One of"); // adiciona primeiro dizer
        everythingCake = new Saying(everythingCake, "EVERYTHING"); // adiciona segundo dizer
        
        // Adiciona esse bolo superdecorado ao pedido
        order.addCake(everythingCake);

        // Exibe a lista completa de bolos e seus custos
        order.printOrder();
    }
}