public class Saying extends CakeDecorator {
    private String saying; // Mensagem personalizada

    public Saying(Cake cake, String saying) {
        super(cake);
        this.saying = saying;
    }

    // Mantém o mesmo custo do bolo original
    @Override
    public int getCost() {
        return cake.getCost();
    }

    // Adiciona o texto personalizado à descrição
    @Override
    public String getDescription() {
        return cake.getDescription() + " with saying \"" + this.saying + "\"";
    }
}