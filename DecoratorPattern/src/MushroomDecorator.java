public class MushroomDecorator extends PizzaDecorator{

    MushroomDecorator(Pizza pizza){
        super(pizza);
    }
    @Override
    public String getDescription() {
        return pizza.getDescription() + " with mushrooms";
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 80;
    }
}
