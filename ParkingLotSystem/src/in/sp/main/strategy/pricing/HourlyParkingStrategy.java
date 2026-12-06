package in.sp.main.strategy.pricing;

import in.sp.main.enums.VehicleType;
import in.sp.main.model.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyParkingStrategy implements PricingStrategy {

    @Override
    public double calculatePrice(Ticket ticket) {
        LocalDateTime exitTime = ticket.getExitTime() != null ? ticket.getExitTime() : LocalDateTime.now();
        long minutes = Duration.between(ticket.getEntryTime(), exitTime).toMinutes();
        long billableHours = Math.max(1, (long) Math.ceil(minutes / 60.0));
        return billableHours * getHourlyRate(ticket.getVehicle().getType());
    }

    private double getHourlyRate(VehicleType type) {
        return switch (type) {
            case BIKE -> 20.0;
            case CAR -> 50.0;
            case TRUCK -> 80.0;
        };
    }
}
