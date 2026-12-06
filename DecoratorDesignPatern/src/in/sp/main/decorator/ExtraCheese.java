package in.sp.main.decorator;

import in.sp.main.pizza.Pizza;

public class ExtraCheese extends ToppingPizza {

    public ExtraCheese(Pizza pizza) {
        super(pizza);
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + 60.0;
    }

    @Override
    public String getDesc() {
        return pizza.getDesc() + " + Extra Cheese";
    }
}
