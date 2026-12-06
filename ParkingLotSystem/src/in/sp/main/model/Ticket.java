package in.sp.main.model;

import in.sp.main.enums.TicketStatus;
import in.sp.main.vehicle.Vehicle;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ticket {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String id;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private TicketStatus status;

    public Ticket(String id, Vehicle vehicle, ParkingSpot parkingSpot, LocalDateTime entryTime) {
        this.id = id;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = entryTime;
        this.status = TicketStatus.ACTIVE;
    }

    public void close(LocalDateTime exitTime) {
        if (this.status == TicketStatus.CLOSED) {
            throw new IllegalStateException("Ticket " + id + " is already closed");
        }
        this.exitTime = exitTime;
        this.status = TicketStatus.CLOSED;
    }

    public String getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public TicketStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id='" + id + '\'' +
                ", vehicle=" + vehicle +
                ", spot=" + parkingSpot +
                ", entryTime=" + entryTime.format(FORMATTER) +
                (exitTime != null ? ", exitTime=" + exitTime.format(FORMATTER) : "") +
                ", status=" + status +
                '}';
    }
}
