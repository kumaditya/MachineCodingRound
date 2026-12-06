package in.sp.main.vehicle;

import in.sp.main.enums.VehicleType;

public class VehicleFactory {

    public static Vehicle createVehicle(VehicleType type, String vrn) {
        if (type == null) {
            throw new IllegalArgumentException("VehicleType cannot be null");
        }
        return switch (type) {
            case CAR -> new Car(vrn);
            case TRUCK -> new Truck(vrn);
            case BIKE -> new Bike(vrn);
        };
    }
}
