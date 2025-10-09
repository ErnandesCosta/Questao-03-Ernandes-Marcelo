public class MultiLayered extends CakeDecorator {
    public MultiLayered(Cake cake) {
        super(cake);
    }

    // Adiciona $5 ao custo do bolo original
    @Override
    public int getCost() {
        return cake.getCost() + 5;
    }

    // Adiciona o texto “Multi-layered” antes da descrição original
    @Override
    public String getDescription() {
        return "Multi-layered " + cake.getDescription();
    }
}