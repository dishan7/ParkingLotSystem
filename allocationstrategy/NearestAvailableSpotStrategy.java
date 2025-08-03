package allocationstrategy;

import parking.ParkingFloor;
import parking.ParkingLot;
import parking.ParkingSpot;
import vehicle.Vehicle;

public class NearestAvailableSpotStrategy implements AllocationStrategy {

    @Override
    public ParkingSpot findParkingSpot(Vehicle vehicle, ParkingLot parkingLot) {
        for(ParkingFloor floor: parkingLot.getParkingFloors()) {
            if(floor.isFloorUnderMaintenance()){
                continue;
            }
            ParkingSpot spot = floor.getAvailableSpot(vehicle);
            if(spot != null){
                return spot;
            }
        }
        return null;
    }
    
}
