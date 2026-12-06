package in.sp.main.gate;

import in.sp.main.model.Ticket;
import in.sp.main.service.ParkingLot;
import in.sp.main.strategy.pricing.PricingStrategy;

import java.time.LocalDateTime;

public class ExitGate {

    private final ParkingLot parkingLot;
    private PricingStrategy pricingStrategy;

    public ExitGate(ParkingLot parkingLot, PricingStrategy pricingStrategy) {
        this.parkingLot = parkingLot;
        this.pricingStrategy = pricingStrategy;
    }

    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        if (pricingStrategy == null) {
            throw new IllegalArgumentException("PricingStrategy cannot be null");
        }
        this.pricingStrategy = pricingStrategy;
    }

    public double unparkVehicle(Ticket ticket) {
        return unparkVehicle(ticket, LocalDateTime.now());
    }

    public double unparkVehicle(Ticket ticket, LocalDateTime exitTime) {
        parkingLot.unparkVehicle(ticket, exitTime);
        double price = pricingStrategy.calculatePrice(ticket);
        System.out.println("[ExitGate] Unparked " + ticket.getVehicle()
                + " from " + ticket.getParkingSpot()
                + " | Ticket: " + ticket.getId()
                + " | Status: " + ticket.getStatus()
                + " | Fee: Rs. " + price);
        return price;
    }
}
