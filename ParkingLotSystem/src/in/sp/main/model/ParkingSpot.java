package in.sp.main.model;

import in.sp.main.enums.SpotType;
import in.sp.main.vehicle.Vehicle;

public class ParkingSpot {

    private final String spotId;
    private final SpotType spotType;
    private Vehicle vehicle;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
    }

    public boolean isAvailable() {
        return vehicle == null;
    }

    public void parkVehicle(Vehicle vehicle) {
        if (!isAvailable()) {
            throw new IllegalStateException("Spot " + spotId + " is already occupied");
        }
        if (vehicle.getSpot() != this.spotType) {
            throw new IllegalArgumentException(
                    "Vehicle " + vehicle + " requires " + vehicle.getSpot() + " spot, not " + spotType);
        }
        this.vehicle = vehicle;
    }

    public void unParkVehicle() {
        this.vehicle = null;
    }

    public String getSpotId() {
        return spotId;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    @Override
    public String toString() {
        return spotId + "[" + spotType + "]";
    }
}
