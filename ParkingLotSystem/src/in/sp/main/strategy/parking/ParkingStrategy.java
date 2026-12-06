package in.sp.main.strategy.parking;

import in.sp.main.model.ParkingFloor;
import in.sp.main.model.ParkingSpot;
import in.sp.main.vehicle.Vehicle;

import java.util.List;
import java.util.Optional;

public interface ParkingStrategy {
    Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle);
}
