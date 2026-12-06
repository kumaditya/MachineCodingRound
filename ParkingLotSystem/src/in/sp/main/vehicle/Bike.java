package in.sp.main.vehicle;

import in.sp.main.enums.SpotType;
import in.sp.main.enums.VehicleType;

public class Bike extends Vehicle {

    public Bike(String vrn) {
        super(vrn, VehicleType.BIKE);
    }

    @Override
    public SpotType getSpot() {
        return SpotType.SMALL;
    }
}
