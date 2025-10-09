public class ChocolateCake extends Cake {
    /**
     * Fornece a descrição específica para este tipo de bolo.
     * Como a classe herda de 'Cake', ela já possui o getCost() padrão de 10.
     */
    @Override
    public String getDescription() {
        return "Chocolate cake";
    }
}
