public class StrawberryCake extends Cake {

    /**
     * Retorna o custo do bolo de morango.
     * Aqui o custo é calculado como o dobro do custo base do bolo (10 * 2 = 20).
     */
    @Override
    public int getCost() {
        // Custo calculado com base no bolo padrão
        return 10 * 2;
    }

    /**
     * Retorna a descrição do bolo.
     * Identifica este bolo como "Strawberry cake".
     */
    @Override
    public String getDescription() {
        return "Strawberry cake";
    }
}
