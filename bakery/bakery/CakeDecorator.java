
public abstract class CakeDecorator extends Cake {
    // Referência ao bolo que está sendo decorado (pode ser um bolo simples ou já
    // decorado)
    protected Cake cake;

    /**
     * Construtor que recebe o bolo a ser decorado.
     * 
     * @param cake O objeto Cake a ser "embrulhado" por esta decoração.
     */

    public CakeDecorator(Cake cake) {
        this.cake = cake;
    }

    /**
     * Força todas as classes de decoração concretas a terem sua própria lógica de
     * descrição.
     */
    public abstract String getDescription();
}