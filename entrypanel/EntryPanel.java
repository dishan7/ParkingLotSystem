package entrypanel;

import parking.ParkingLot;
import parking.ParkingSpot;
import parkingticket.ParkingTicket;
import allocationstrategy.AllocationStrategy;
import vehicle.Vehicle;

public class EntryPanel {
    
    private AllocationStrategy allocationStrategy;

    public void changeParkingStrategy(AllocationStrategy allocationStrategy) {
        this.allocationStrategy = allocationStrategy;
    }

    public ParkingTicket parkVehicle(Vehicle vehicle, ParkingLot parkingLot) {
        ParkingSpot spot = allocationStrategy.findParkingSpot(vehicle, parkingLot);
        ParkingTicket ticket = null;
        if(spot != null){
            spot.parkVehicle(vehicle);
            ticket = new ParkingTicket(vehicle, spot, System.currentTimeMillis());
            parkingLot.issueTicket(ticket);
        }
        return ticket;
    }

}
