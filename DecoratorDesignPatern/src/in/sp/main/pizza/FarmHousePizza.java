package in.sp.main.pizza;

public class FarmHousePizza implements Pizza {

    @Override
    public double getPrice() {
        return 250.0;
    }

    @Override
    public String getDesc() {
        return "FarmHouse Pizza";
    }
}
