package in.sp.main.service;

import in.sp.main.enums.TicketStatus;
import in.sp.main.model.ParkingFloor;
import in.sp.main.model.ParkingSpot;
import in.sp.main.model.Ticket;
import in.sp.main.strategy.parking.FirstAvailableStrategy;
import in.sp.main.strategy.parking.ParkingStrategy;
import in.sp.main.vehicle.Vehicle;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class ParkingLot {

    private static volatile ParkingLot instance;

    private final List<ParkingFloor> parkingFloors;
    private ParkingStrategy parkingStrategy;
    private final Map<String, Ticket> activeTickets;
    private final AtomicInteger ticketCounter;

    private ParkingLot() {
        this.parkingFloors = new ArrayList<>();
        this.parkingStrategy = new FirstAvailableStrategy();
        this.activeTickets = new HashMap<>();
        this.ticketCounter = new AtomicInteger(1);
    }

    public static ParkingLot getInstance() {
        if (instance == null) {
            synchronized (ParkingLot.class) {
                if (instance == null) {
                    instance = new ParkingLot();
                }
            }
        }
        return instance;
    }

    public void addFloor(ParkingFloor floor) {
        parkingFloors.add(floor);
    }

    public List<ParkingFloor> getParkingFloors() {
        return Collections.unmodifiableList(parkingFloors);
    }

    public void setParkingStrategy(ParkingStrategy parkingStrategy) {
        if (parkingStrategy == null) {
            throw new IllegalArgumentException("ParkingStrategy cannot be null");
        }
        this.parkingStrategy = parkingStrategy;
    }

    public synchronized Ticket parkVehicle(Vehicle vehicle) {
        Optional<ParkingSpot> spotOpt = parkingStrategy.findSpot(parkingFloors, vehicle);
        if (spotOpt.isEmpty()) {
            throw new IllegalStateException("No available " + vehicle.getSpot() + " spot for " + vehicle);
        }
        ParkingSpot spot = spotOpt.get();
        spot.parkVehicle(vehicle);
        return createTicket(vehicle, spot);
    }

    public Ticket createTicket(Vehicle vehicle, ParkingSpot spot) {
        String ticketId = "TKT-" + ticketCounter.getAndIncrement();
        Ticket ticket = new Ticket(ticketId, vehicle, spot, LocalDateTime.now());
        activeTickets.put(ticketId, ticket);
        return ticket;
    }

    public synchronized void unparkVehicle(Ticket ticket) {
        unparkVehicle(ticket, LocalDateTime.now());
    }

    public synchronized void unparkVehicle(Ticket ticket, LocalDateTime exitTime) {
        if (ticket == null || ticket.getStatus() != TicketStatus.ACTIVE || !activeTickets.containsKey(ticket.getId())) {
            throw new IllegalArgumentException("Invalid or already closed ticket: " + (ticket != null ? ticket.getId() : "null"));
        }
        ticket.getParkingSpot().unParkVehicle();
        ticket.close(exitTime);
        activeTickets.remove(ticket.getId());
    }
}
