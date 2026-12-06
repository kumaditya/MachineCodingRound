package in.sp.main;

import in.sp.main.enums.SpotType;
import in.sp.main.enums.VehicleType;
import in.sp.main.gate.EntryGate;
import in.sp.main.gate.ExitGate;
import in.sp.main.model.ParkingFloor;
import in.sp.main.model.ParkingSpot;
import in.sp.main.model.Ticket;
import in.sp.main.service.ParkingLot;
import in.sp.main.strategy.parking.FirstAvailableStrategy;
import in.sp.main.strategy.parking.LeastOccupiedStrategy;
import in.sp.main.strategy.pricing.FlatParkingStrategy;
import in.sp.main.strategy.pricing.HourlyParkingStrategy;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        // 1. Initialize Singleton ParkingLot with 2 floors
        ParkingLot parkingLot = ParkingLot.getInstance();

        ParkingFloor floor1 = new ParkingFloor(1, List.of(
                new ParkingSpot("F1-S1", SpotType.SMALL),
                new ParkingSpot("F1-M1", SpotType.MEDIUM),
                new ParkingSpot("F1-M2", SpotType.MEDIUM),
                new ParkingSpot("F1-L1", SpotType.LARGE)
        ));

        ParkingFloor floor2 = new ParkingFloor(2, List.of(
                new ParkingSpot("F2-S1", SpotType.SMALL),
                new ParkingSpot("F2-M1", SpotType.MEDIUM),
                new ParkingSpot("F2-L1", SpotType.LARGE)
        ));

        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        EntryGate entryGate = new EntryGate(parkingLot);
        ExitGate exitGate = new ExitGate(parkingLot, new HourlyParkingStrategy());

        // 2. Park vehicles using FirstAvailableStrategy (fills Floor 1 first)
        System.out.println("=== Parking with FirstAvailableStrategy ===");
        parkingLot.setParkingStrategy(new FirstAvailableStrategy());
        Ticket bikeTicket = entryGate.enterVehicle(VehicleType.BIKE, "MH-12-BK-1001");
        Ticket car1Ticket = entryGate.enterVehicle(VehicleType.CAR, "MH-12-CR-2002");
        Ticket truckTicket = entryGate.enterVehicle(VehicleType.TRUCK, "MH-12-TR-3003");

        // 3. Switch to LeastOccupiedStrategy (Floor 1 has 3 occupied, Floor 2 has 0 -> picks Floor 2)
        System.out.println("\n=== Switching to LeastOccupiedStrategy ===");
        parkingLot.setParkingStrategy(new LeastOccupiedStrategy());
        Ticket car2Ticket = entryGate.enterVehicle(VehicleType.CAR, "MH-14-CR-4004");

        // 4. Unpark with HourlyParkingStrategy (simulating 3 hours stay for Car 1)
        System.out.println("\n=== Unparking with HourlyParkingStrategy ===");
        exitGate.unparkVehicle(car1Ticket, car1Ticket.getEntryTime().plusHours(3));

        // 5. Switch to FlatParkingStrategy and unpark Bike & Truck
        System.out.println("\n=== Switching to FlatParkingStrategy ===");
        exitGate.setPricingStrategy(new FlatParkingStrategy());
        exitGate.unparkVehicle(bikeTicket, bikeTicket.getEntryTime().plusHours(2));
        exitGate.unparkVehicle(truckTicket, truckTicket.getEntryTime().plusHours(5));

        // 6. Verify freed spot F1-M1 can be reused and unpark remaining car
        System.out.println("\n=== Reusing Freed Spot ===");
        parkingLot.setParkingStrategy(new FirstAvailableStrategy());
        Ticket car3Ticket = entryGate.enterVehicle(VehicleType.CAR, "DL-01-CR-5005");
        exitGate.unparkVehicle(car2Ticket, car2Ticket.getEntryTime().plusMinutes(45));
        exitGate.unparkVehicle(car3Ticket, car3Ticket.getEntryTime().plusHours(1));
    }
}
