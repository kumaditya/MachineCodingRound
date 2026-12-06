package in.sp.main.model;

import in.sp.main.enums.SpotType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ParkingFloor {

    private final int floorId;
    private final List<ParkingSpot> spotsList;

    public ParkingFloor(int floorId) {
        this.floorId = floorId;
        this.spotsList = new ArrayList<>();
    }

    public ParkingFloor(int floorId, List<ParkingSpot> spots) {
        this.floorId = floorId;
        this.spotsList = new ArrayList<>(spots);
    }

    public void addSpot(ParkingSpot spot) {
        spotsList.add(spot);
    }

    public Optional<ParkingSpot> findAvailableSpot(SpotType spotType) {
        for (ParkingSpot spot : spotsList) {
            if (spot.getSpotType() == spotType && spot.isAvailable()) {
                return Optional.of(spot);
            }
        }
        return Optional.empty();
    }

    public long getOccupiedSpotCount() {
        return spotsList.stream().filter(spot -> !spot.isAvailable()).count();
    }

    public int getFloorId() {
        return floorId;
    }

    public List<ParkingSpot> getSpotsList() {
        return Collections.unmodifiableList(spotsList);
    }
}
