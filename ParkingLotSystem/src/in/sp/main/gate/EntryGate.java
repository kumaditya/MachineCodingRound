package in.sp.main.gate;

import in.sp.main.enums.VehicleType;
import in.sp.main.model.Ticket;
import in.sp.main.service.ParkingLot;
import in.sp.main.vehicle.Vehicle;
import in.sp.main.vehicle.VehicleFactory;

public class EntryGate {

    private final ParkingLot parkingLot;

    public EntryGate(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    public Ticket enterVehicle(VehicleType vehicleType, String vrn) {
        Vehicle vehicle = VehicleFactory.createVehicle(vehicleType, vrn);
        Ticket ticket = parkingLot.parkVehicle(vehicle);
        System.out.println("[EntryGate] Parked " + vehicle + " -> " + ticket);
        return ticket;
    }
}
