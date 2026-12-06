package in.sp.main.vehicle;

import in.sp.main.enums.SpotType;
import in.sp.main.enums.VehicleType;

public class Truck extends Vehicle {

    public Truck(String vrn) {
        super(vrn, VehicleType.TRUCK);
    }

    @Override
    public SpotType getSpot() {
        return SpotType.LARGE;
    }
}
