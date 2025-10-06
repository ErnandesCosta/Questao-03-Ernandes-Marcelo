public class StrawberryCake extends Cake {
    @Override
    public int getCost() {
        // Custo calculado com base no bolo padrão
        return 10 * 2;
    }

    @Override
    public String getDescription() {
        return "Strawberry cake";
    }
}

