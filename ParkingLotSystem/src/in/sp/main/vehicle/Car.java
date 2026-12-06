package in.sp.main.vehicle;

import in.sp.main.enums.SpotType;
import in.sp.main.enums.VehicleType;

public class Car extends Vehicle {

    public Car(String vrn) {
        super(vrn, VehicleType.CAR);
    }

    @Override
    public SpotType getSpot() {
        return SpotType.MEDIUM;
    }
}
