package in.sp.main.decorator;

import in.sp.main.pizza.Pizza;

public class OnionPizza extends ToppingPizza {

    public OnionPizza(Pizza pizza) {
        super(pizza);
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + 40.0;
    }

    @Override
    public String getDesc() {
        return pizza.getDesc() + " + Onion";
    }
}
