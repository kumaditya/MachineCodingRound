package in.sp.main.strategy.parking;

import in.sp.main.model.ParkingFloor;
import in.sp.main.model.ParkingSpot;
import in.sp.main.vehicle.Vehicle;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class LeastOccupiedStrategy implements ParkingStrategy {

    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle) {
        return floors.stream()
                .filter(floor -> floor.findAvailableSpot(vehicle.getSpot()).isPresent())
                .min(Comparator.comparingLong(ParkingFloor::getOccupiedSpotCount))
                .flatMap(floor -> floor.findAvailableSpot(vehicle.getSpot()));
    }
}
