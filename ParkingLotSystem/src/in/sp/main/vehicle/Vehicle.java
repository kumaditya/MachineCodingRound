package in.sp.main.vehicle;

import in.sp.main.enums.SpotType;
import in.sp.main.enums.VehicleType;

public abstract class Vehicle {

    private final String vrn;
    private final VehicleType vehicleType;

    protected Vehicle(String vrn, VehicleType vehicleType) {
        if (vrn == null || vrn.isBlank()) {
            throw new IllegalArgumentException("Vehicle registration number cannot be empty");
        }
        this.vrn = vrn;
        this.vehicleType = vehicleType;
    }

    public String getVrn() {
        return vrn;
    }

    public VehicleType getType() {
        return vehicleType;
    }

    public abstract SpotType getSpot();

    @Override
    public String toString() {
        return vehicleType + "(" + vrn + ")";
    }
}
