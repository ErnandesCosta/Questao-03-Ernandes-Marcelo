public class Saying extends CakeDecorator {
    private String saying;

    public Saying(Cake cake, String saying) {
        super(cake);
        this.saying = saying;
    }

    @Override
    public int getCost() {
        return cake.getCost();
    }

    @Override
    public String getDescription() {
        return cake.getDescription() + " with saying \"" + this.saying + "\"";
    }
}