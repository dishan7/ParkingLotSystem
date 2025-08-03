package allocationstrategy;

import parking.ParkingLot;
import parking.ParkingSpot;
import vehicle.Vehicle;

public interface AllocationStrategy {

    public ParkingSpot findParkingSpot(Vehicle vehicle, ParkingLot parkingLot);

}
