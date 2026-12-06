package in.sp.main.pizza;

public class MargheritaPizza implements Pizza {

    @Override
    public double getPrice() {
        return 200.0;
    }

    @Override
    public String getDesc() {
        return "Margherita Pizza";
    }
}
