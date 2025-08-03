package parking;

import vehicle.Vehicle;
import vehicle.VehicleType;

public class ParkingSpot {

    private long parkingSpotId;
    private Vehicle parkedVehicle;
    private boolean isOccupied;
    private ParkingSpotType parkingSpotType;
    
    public ParkingSpot() {
    }

    public ParkingSpot(long parkingSpotId, Vehicle parkedVehicle, boolean isOccupied, ParkingSpotType parkingSpotType) {
        this.parkingSpotId = parkingSpotId;
        this.parkedVehicle = parkedVehicle;
        this.isOccupied = isOccupied;
        this.parkingSpotType = parkingSpotType;
    }

    public boolean canFitVehicle(Vehicle vehicle){
        return (vehicle.getVehicleType() == VehicleType.TWO_WHEELER && this.parkingSpotType == ParkingSpotType.TWO_WHEELER) ||
               (vehicle.getVehicleType() == VehicleType.FOUR_WHEELER && this.parkingSpotType == ParkingSpotType.FOUR_WHEELER);
    }

    public void parkVehicle(Vehicle vehicle){
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
        // Additional logic to update parking spot status in the parking floor
    }

    public void unparkVehicle(Vehicle vehicle) {
        this.parkedVehicle = null;
        this.isOccupied = false;
        // Additional logic to update parking spot status in the parking floor
    }

    public long getParkingSpotId() {
        return parkingSpotId;
    }

    public void setParkingSpotId(long parkingSpotId) {
        this.parkingSpotId = parkingSpotId;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public void setParkedVehicle(Vehicle parkedVehicle) {
        this.parkedVehicle = parkedVehicle;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean isOccupied) {
        this.isOccupied = isOccupied;
    }

    public ParkingSpotType getParkingSpotType() {
        return parkingSpotType;
    }

    public void setParkingSpotType(ParkingSpotType parkingSpotType) {
        this.parkingSpotType = parkingSpotType;
    }

    
}
