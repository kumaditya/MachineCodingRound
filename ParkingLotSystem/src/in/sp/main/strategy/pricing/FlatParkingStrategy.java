package in.sp.main.strategy.pricing;

import in.sp.main.enums.VehicleType;
import in.sp.main.model.Ticket;

public class FlatParkingStrategy implements PricingStrategy {

    @Override
    public double calculatePrice(Ticket ticket) {
        return getFlatRate(ticket.getVehicle().getType());
    }

    private double getFlatRate(VehicleType type) {
        return switch (type) {
            case BIKE -> 30.0;
            case CAR -> 100.0;
            case TRUCK -> 150.0;
        };
    }
}
