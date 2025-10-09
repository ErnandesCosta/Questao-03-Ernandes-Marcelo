public class VanillaCake extends Cake {

    /**
     * Retorna a descrição do bolo.
     * Identifica este bolo como "Vanilla cake".
     * O custo é o padrão da classe Cake (10), herdado do método getCost().
     */
    @Override
    public String getDescription() {
        return "Vanilla cake";
    }
}
