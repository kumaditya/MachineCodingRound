package in.sp.main;

import in.sp.main.decorator.ExtraCheese;
import in.sp.main.decorator.OnionPizza;
import in.sp.main.pizza.FarmHousePizza;
import in.sp.main.pizza.MargheritaPizza;
import in.sp.main.pizza.Pizza;

public class Main {

    public static void main(String[] args) {
        Pizza margherita = new MargheritaPizza();
        printOrder(margherita);

        Pizza margheritaWithCheese = new ExtraCheese(new MargheritaPizza());
        printOrder(margheritaWithCheese);

        Pizza loadedFarmHouse = new ExtraCheese(new OnionPizza(new FarmHousePizza()));
        printOrder(loadedFarmHouse);

        // Demonstrating stacking the same decorator multiple times
        Pizza doubleCheeseFarmHouse = new ExtraCheese(loadedFarmHouse);
        printOrder(doubleCheeseFarmHouse);
    }

    private static void printOrder(Pizza pizza) {
        System.out.println(pizza.getDesc() + " -> Rs. " + pizza.getPrice());
    }
}
