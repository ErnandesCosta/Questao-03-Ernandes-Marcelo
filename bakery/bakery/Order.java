import java.util.ArrayList;
import java.util.List;

/**
 * Store a collection of cakes being ordered by a customer
 */
public class Order {
    private final List<Cake> cakes = new ArrayList<>(); // Lista que contém os bolos do pedido

    /**
     * Adiciona um bolo à lista do pedido.
     */
    public void addCake(Cake cake) {
        cakes.add(cake);
    }

    /**
     * Exibe todos os bolos, mostrando custo e descrição formatados.
     */
    public void printOrder() {
        for (Cake cake : cakes) {
            System.out.printf("   %2d  %s\n", cake.getCost(), cake.getDescription());
        }
    }
}
