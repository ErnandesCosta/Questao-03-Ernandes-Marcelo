public class Sprinkles extends CakeDecorator {

    /**
     * Construtor que recebe o bolo a ser decorado.
     * 
     * @param cake O bolo original que receberá os sprinkles.
     */
    public Sprinkles(Cake cake) {
        super(cake); // Chama o construtor da classe base CakeDecorator
    }

    /**
     * Retorna o custo total do bolo com sprinkles.
     * Adiciona 2 unidades ao custo do bolo original.
     */

    @Override
    public int getCost() {
        return cake.getCost() + 2;
    }

    /**
     * Retorna a descrição do bolo incluindo os sprinkles.
     * Combina a descrição do bolo original com a adição "with sprinkles".
     */
    @Override
    public String getDescription() {
        return cake.getDescription() + " with sprinkles";
    }
}