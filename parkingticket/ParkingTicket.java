package parkingticket;

import parking.ParkingSpot;
import vehicle.Vehicle;

public class ParkingTicket {

    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    private long entryTime;
    
    public ParkingTicket() {
    }

    public ParkingTicket(Vehicle vehicle, ParkingSpot parkingSpot, long entryTime) {
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicleRegistrationNumber(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(long entryTime) {
        this.entryTime = entryTime;
    }
}
