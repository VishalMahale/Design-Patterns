public class OlivesDecorator extends PizzaDecorator{

    OlivesDecorator(Pizza pizza){
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " with olives.";
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 100;
    }
}
