package parking;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import vehicle.Vehicle;

public class ParkingFloor {
    
    private int floorNumber;
    private boolean isFloorUnderMaintenance;
    private HashMap<ParkingSpotType, HashSet<ParkingSpot>> parkingSpots;
    
    public ParkingFloor() {
    }

    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.isFloorUnderMaintenance = false;
        this.parkingSpots = new HashMap<>();
        for(ParkingSpotType type : ParkingSpotType.values()){
            parkingSpots.put(type, new HashSet<>());
        }
        
    }

    public void addSpot(ParkingSpot parkingSpot){
        parkingSpots.get(parkingSpot.getParkingSpotType()).add(parkingSpot);
    }

    public ParkingSpot getAvailableSpot(Vehicle vehicle) {
        if(isFloorUnderMaintenance){
            return null;
        }

        for(Map.Entry<ParkingSpotType, HashSet<ParkingSpot>> entry : parkingSpots.entrySet()) {
            for(ParkingSpot spot : entry.getValue()) {
                if(!spot.isOccupied() && spot.canFitVehicle(vehicle)) {
                    return spot;
                }
            }
        }
        return null;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public boolean isFloorUnderMaintenance() {
        return isFloorUnderMaintenance;
    }

    public void setFloorUnderMaintenance(boolean isFloorUnderMaintenance) {
        this.isFloorUnderMaintenance = isFloorUnderMaintenance;
    }

    public HashMap<ParkingSpotType, HashSet<ParkingSpot>> getParkingSpots() {
        return parkingSpots;
    }

    public void setParkingSpots(HashMap<ParkingSpotType, HashSet<ParkingSpot>> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }

    
}
