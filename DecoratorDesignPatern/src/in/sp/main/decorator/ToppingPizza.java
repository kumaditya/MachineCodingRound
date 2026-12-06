package in.sp.main.decorator;

import in.sp.main.pizza.Pizza;

public abstract class ToppingPizza implements Pizza {

    protected final Pizza pizza;

    protected ToppingPizza(Pizza pizza) {
        if (pizza == null) {
            throw new IllegalArgumentException("Base pizza cannot be null");
        }
        this.pizza = pizza;
    }
}
