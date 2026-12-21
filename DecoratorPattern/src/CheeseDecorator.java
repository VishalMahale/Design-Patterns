public class CheeseDecorator extends PizzaDecorator{

    CheeseDecorator(Pizza pizza){
        super(pizza);
    }
    @Override
    public String getDescription() {
        return pizza.getDescription() + " with extra cheese";
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 50;
    }
}
