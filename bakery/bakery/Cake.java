
public abstract class Cake {
    // Custo base padrão de qualquer bolo simples
    private final int CAKE_COST = 10;

    /**
     * Retorna o custo base do bolo.
     */
    public int getCost() {
        return CAKE_COST;
    }

    /**
     * Cada bolo (ou decoração) deve ter sua própria descrição.
     */
    public abstract String getDescription();
}
